package vn.axonactive.onlineexaminationapplication.controller.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import vn.axonactive.onlineexaminationapplication.constant.Common;
import vn.axonactive.onlineexaminationapplication.dto.request.QuestionRequest;
import vn.axonactive.onlineexaminationapplication.dto.response.APIResponse;
import vn.axonactive.onlineexaminationapplication.dto.response.QuestionResponse;
import vn.axonactive.onlineexaminationapplication.service.QuestionService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@CrossOrigin(origins = "*")
@RestController
@RequestMapping(Common.API_PATH + Common.API_VERSION + "/questions")
public class QuestionRestController {

    @Autowired
    private QuestionService questionService;

    @PostMapping()
    public APIResponse<QuestionResponse> createQuestion(@RequestBody QuestionRequest entity) {
        try {
            QuestionResponse newQuestion = questionService.createQuestion(entity);
            return APIResponse.success(201, "Create question successfully", newQuestion);
        } catch (Exception e) {
            return APIResponse.fail(400, "Create question failed", e.getMessage());
        }
    }
    
    @GetMapping("/{id}")
    public APIResponse<QuestionResponse> getQuestionById(@PathVariable Long id) {
        try {
            QuestionResponse question = questionService.getQuestionById(id);
            return APIResponse.success(200, "Get question succesfully", question);
        } catch (Exception e) {
            return APIResponse.fail(404, "Question not found", e.getMessage());
        }
    }

    @GetMapping()
    public APIResponse<List<QuestionResponse>> getAllQuestions() {
        try {
            List<QuestionResponse> questions = questionService.getAllQuestions();
            return APIResponse.success(200, "Get all questions successfully", questions);
        } catch (Exception e) {
            return APIResponse.fail(404, "Questions not found", e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public APIResponse<QuestionResponse> updateQuestion(@PathVariable Long id,
            @RequestBody QuestionRequest questionDetails) {
        try {
            QuestionResponse updatedQuestion = questionService.updateQuestion(id, questionDetails);
            return APIResponse.success(200, "Update question successfully", updatedQuestion);
        } catch (Exception e) {
            return APIResponse.fail(400, "Update question failed", e.getMessage());
        }
    }
    
    @DeleteMapping("/{id}")
    public APIResponse<QuestionResponse> deleteQuestion(@PathVariable Long id) {
        try {
            questionService.deleteQuestionById(id);
            return APIResponse.success(200, "Delete question successfully", null);
        } catch (Exception e) {
            return APIResponse.fail(400, "Delete question failed", e.getMessage());
        }
    }
}
