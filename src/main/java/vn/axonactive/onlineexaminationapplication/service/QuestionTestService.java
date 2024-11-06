package vn.axonactive.onlineexaminationapplication.service;

import java.util.List;

import vn.axonactive.onlineexaminationapplication.dto.response.QuestionTestResponse;

public interface QuestionTestService {
    QuestionTestResponse createQuestionTest(Long questionId, Long testId);

    QuestionTestResponse getQuestionTestById(Long questionId, Long testId);
    
    void deleteQuestionTestById(Long questionId, Long testId);

    List<QuestionTestResponse> getQuestionTestByQuestionId(Long questionId);

    List<QuestionTestResponse> getQuestionTestByTestId(Long testId);
}
