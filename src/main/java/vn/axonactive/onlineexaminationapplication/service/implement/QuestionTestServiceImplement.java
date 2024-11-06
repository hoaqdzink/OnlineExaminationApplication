package vn.axonactive.onlineexaminationapplication.service.implement;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import vn.axonactive.onlineexaminationapplication.dto.response.QuestionTestResponse;
import vn.axonactive.onlineexaminationapplication.entity.*;
import vn.axonactive.onlineexaminationapplication.repository.*;

import vn.axonactive.onlineexaminationapplication.service.QuestionTestService;

@Service
public class QuestionTestServiceImplement implements QuestionTestService {
    @Autowired
    private QuestionTestRepository questionTestRepository;

    @Autowired 
    private QuestionRepository questionRepository;

    @Autowired
    private TestRepository testRepository;

    @Override
    public QuestionTestResponse createQuestionTest(Long questionId, Long testId) {
        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new RuntimeException("Question not found with id: " + questionId));

        Test test = testRepository.findById(testId)
                .orElseThrow(() -> new RuntimeException("Test not found with id: " + testId));

        QuestionTest questionTest = QuestionTest.builder()
                .question(question)
                .test(test)
                .build();

        QuestionTest savedQuestionTest = questionTestRepository.save(questionTest);

        return convertToResponse(savedQuestionTest);
    }

    @Override
    public QuestionTestResponse getQuestionTestById(Long questionId, Long testId) {
        QuestionTest questionTest = questionTestRepository.getQuestionTestByQuestionIdAndTestId(questionId, testId);

        if (questionTest == null) {
            throw new RuntimeException(
                    "QuestionTest not found with questionId: " + questionId + " and testId: " + testId);
        }
        
        return convertToResponse(questionTest);
    }

    @Override
    public void deleteQuestionTestById(Long questionId, Long testId) {
        QuestionTest questionTest = questionTestRepository.getQuestionTestByQuestionIdAndTestId(questionId, testId);

        if (questionTest == null) {
            throw new RuntimeException("QuestionTest not found with questionId: " + questionId + " and testId: " + testId);
        }
        questionTestRepository.delete(questionTest);
    }

    @Override
    public List<QuestionTestResponse> getQuestionTestByQuestionId(Long questionId) {
        List<QuestionTest> questionTests = questionTestRepository.getQuestionTestByQuestionId(questionId);

        if (questionTests.isEmpty()) {
            throw new RuntimeException("QuestionTest not found with questionId: " + questionId);
        }

        return questionTests.stream().map(this::convertToResponse).collect(Collectors.toList());
    }

    @Override
    public List<QuestionTestResponse> getQuestionTestByTestId(Long testId) {
        List<QuestionTest> questionTests = questionTestRepository.getQuestionTestByTestId(testId);

        if (questionTests.isEmpty()) {
            throw new RuntimeException("QuestionTest not found with testId: " + testId);
        }

        return questionTests.stream().map(this::convertToResponse).collect(Collectors.toList());
    }

    public QuestionTest convertToEntity(QuestionTestResponse response) {
        return QuestionTest.builder()
                .question(Question.builder().Id(response.getQuestionId()).build())
                .test(Test.builder().Id(response.getTestId()).build())
                .build();
    }

    public QuestionTestResponse convertToResponse(QuestionTest entity) {
        return QuestionTestResponse.builder()
                .questionId(entity.getQuestion().getId())
                .testId(entity.getTest().getId())
                .questionContent(entity.getQuestion().getQuestionText())
                .questionType(entity.getQuestion().getQuestionType())
                .choiceA(entity.getQuestion().getChoiceA())
                .choiceB(entity.getQuestion().getChoiceB())
                .choiceC(entity.getQuestion().getChoiceC())
                .choiceD(entity.getQuestion().getChoiceD())
                .correctAnswer(entity.getQuestion().getCorrectAnswer())
                .testTitle(entity.getTest().getTitle())
                .testDescription(entity.getTest().getDescription())
                .testDuration(entity.getTest().getDuration())
                .build();
    }

}
