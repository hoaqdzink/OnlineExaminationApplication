package vn.axonactive.onlineexaminationapplication.service;

import java.util.List;

import vn.axonactive.onlineexaminationapplication.dto.request.QuestionRequest;
import vn.axonactive.onlineexaminationapplication.dto.response.QuestionResponse;

public interface QuestionService {
    QuestionResponse createQuestion(QuestionRequest question);
    QuestionResponse updateQuestion(Long id, QuestionRequest question);
    QuestionResponse getQuestionById(Long id);
    List<QuestionResponse> getAllQuestions();
    void deleteQuestionById(Long id);
}
