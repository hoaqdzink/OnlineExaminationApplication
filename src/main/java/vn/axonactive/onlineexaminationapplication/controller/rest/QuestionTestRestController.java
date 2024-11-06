package vn.axonactive.onlineexaminationapplication.controller.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import vn.axonactive.onlineexaminationapplication.constant.Common;
import vn.axonactive.onlineexaminationapplication.dto.request.QuestionTestRequest;
import vn.axonactive.onlineexaminationapplication.dto.response.APIResponse;
import vn.axonactive.onlineexaminationapplication.dto.response.QuestionTestResponse;
import vn.axonactive.onlineexaminationapplication.service.QuestionTestService;


@CrossOrigin(origins = "*")
@RestController
@RequestMapping(Common.API_PATH + Common.API_VERSION )
public class QuestionTestRestController {
    
    @Autowired
    private QuestionTestService questionTestService;

    @PostMapping("/question/test")
    public APIResponse<QuestionTestResponse> addQuestionToTest(@RequestBody QuestionTestRequest entity) {
        try {
            QuestionTestResponse questionTestResponse = questionTestService.createQuestionTest(entity.getQuestionId(),
                    entity.getTestId());

            return APIResponse.success(HttpStatus.CREATED.value(), "Add question to test successfully", questionTestResponse);
        } catch (Exception e) {
            return APIResponse.fail(400, "Create test failed", e.getMessage());
        }
    }


    @GetMapping("/test/question/{questionId}")
    public APIResponse<List<QuestionTestResponse>> getQuestionTestByQuestionId(@PathVariable Long questionId) {
        try {
            List<QuestionTestResponse> questionTestResponse = questionTestService
                    .getQuestionTestByQuestionId(questionId);

            return APIResponse.success(200, "Get question test by question id successfully", questionTestResponse);
        } catch (Exception e) {
            return APIResponse.fail(404, "Question test not found", e.getMessage());
        }
    }

    @GetMapping("/question/test/{testId}")
    public APIResponse<List<QuestionTestResponse>> getQuestionTestByTestId(@PathVariable Long testId) {
        try {
            List<QuestionTestResponse> questionTestResponse = questionTestService.getQuestionTestByTestId(testId);

            return APIResponse.success(200, "Get question test by test id successfully", questionTestResponse);
        } catch (Exception e) {
            return APIResponse.fail(404, "Question test not found", e.getMessage());
        }
    }

    
    @DeleteMapping("/question/test")
    public APIResponse<String> deleteQuestionTestById(@RequestBody QuestionTestRequest entity) {
        try {
            questionTestService.deleteQuestionTestById(entity.getQuestionId(), entity.getTestId());
            return APIResponse.success(200, "Delete question test successfully", "Delete question test successfully");
        } catch (Exception e) {
            return APIResponse.fail(404, "Question test not found", e.getMessage());
        }
    }
}
