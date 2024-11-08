package vn.axonactive.onlineexaminationapplication.service.implement;

import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import jakarta.persistence.EntityNotFoundException;
import vn.axonactive.onlineexaminationapplication.dto.request.QuestionRequest;
import vn.axonactive.onlineexaminationapplication.dto.response.QuestionResponse;
import vn.axonactive.onlineexaminationapplication.entity.Question;
import vn.axonactive.onlineexaminationapplication.entity.QuestionTest;
import vn.axonactive.onlineexaminationapplication.repository.QuestionRepository;
import vn.axonactive.onlineexaminationapplication.repository.QuestionTestRepository;
import vn.axonactive.onlineexaminationapplication.service.QuestionService;

@Service
public class QuestionServiceImplement implements QuestionService {

    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private QuestionTestRepository questionTestRepository;

    @Override
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    public QuestionResponse createQuestion(QuestionRequest question) {
        Question entity = convertToEntity(question);
        Question savedEntity = questionRepository.save(entity);
        return convertToResponse(savedEntity);
    }

    @Override
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    public QuestionResponse updateQuestion(Long id, QuestionRequest question) {
        Question existingQuestion = questionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Question not found with ID: " + id));

        updateFieldIfNotNull(question.getQuestionText(), existingQuestion::setQuestionText);
        updateFieldIfNotNull(question.getQuestionType(), existingQuestion::setQuestionType);
        updateFieldIfNotNull(question.getChoiceA(), existingQuestion::setChoiceA);
        updateFieldIfNotNull(question.getChoiceB(), existingQuestion::setChoiceB);
        updateFieldIfNotNull(question.getChoiceC(), existingQuestion::setChoiceC);
        updateFieldIfNotNull(question.getChoiceD(), existingQuestion::setChoiceD);
        updateFieldIfNotNull(question.getCorrectAnswer(), existingQuestion::setCorrectAnswer);
        updateFieldIfNotNull(question.getScore(), existingQuestion::setScore);

        Question updatedQuestion = questionRepository.save(existingQuestion);

        return convertToResponse(updatedQuestion);
    }

    @Override
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    public QuestionResponse getQuestionById(Long id) {
        Question question = questionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Question not found with ID: " + id));
        return convertToResponse(question);
    }

    @Override
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    public List<QuestionResponse> getAllQuestions() {
        List<Question> questions = questionRepository.findAll();
        return questions.stream().map(this::convertToResponse).toList();
    }

    @Override
    @PreAuthorize("hasAnyRole('ADMIN', 'TEACHER')")
    public void deleteQuestionById(Long id) {
        if (!questionRepository.existsById(id)) {
            throw new EntityNotFoundException("Test không tồn tại với ID: " + id);
        }

        List<QuestionTest> questionTests = questionTestRepository.getQuestionTestByQuestionId(id);
        questionTestRepository.deleteAll(questionTests);

        questionRepository.deleteById(id);
    }

    private Question convertToEntity(QuestionRequest request) {
        return Question.builder()
                .questionText(request.getQuestionText())
                .questionType(request.getQuestionType())
                .choiceA(request.getChoiceA())
                .choiceB(request.getChoiceB())
                .choiceC(request.getChoiceC())
                .choiceD(request.getChoiceD())
                .correctAnswer(request.getCorrectAnswer())
                .score(request.getScore())
                .build();
    }

    private QuestionResponse convertToResponse(Question question) {
        return QuestionResponse.builder()
                .id(question.getId())
                .questionText(question.getQuestionText())
                .questionType(question.getQuestionType())
                .choiceA(question.getChoiceA())
                .choiceB(question.getChoiceB())
                .choiceC(question.getChoiceC())
                .choiceD(question.getChoiceD())
                .correctAnswer(question.getCorrectAnswer())
                .score(question.getScore())
                .build();
    }

    private <T> void updateFieldIfNotNull(T value, Consumer<T> setter) {
        Optional.ofNullable(value).ifPresent(setter);
    }
}
