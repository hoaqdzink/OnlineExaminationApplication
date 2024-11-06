package vn.axonactive.onlineexaminationapplication.controller.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;

import vn.axonactive.onlineexaminationapplication.constant.Common;
import vn.axonactive.onlineexaminationapplication.dto.request.UserTestRequest;
import vn.axonactive.onlineexaminationapplication.dto.response.*;
import vn.axonactive.onlineexaminationapplication.service.UserTestService;

import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping(Common.API_PATH + Common.API_VERSION)
public class UserTestRestController {

    @Autowired
    private UserTestService userTestService;

    @GetMapping("student/{userId}")
    public APIResponse<List<UserTestResponse>> getTestsByUser(@Param(value = "userId") String userId) {
        APIResponse<List<UserTestResponse>> response = new APIResponse<>();
        try {
            List<UserTestResponse> userTestResponse = userTestService.getTestsForUser(userId);
            response = APIResponse.success(200, "User test information", userTestResponse);
        } catch (Exception e) {
            response = APIResponse.fail(500, e.getMessage());
        }
        return response;
    }

    @GetMapping("test/{testId}")
    public APIResponse<List<UserTestResponse>> getUsersByTest(@Param(value = "testId") Long testId) {
        APIResponse<List<UserTestResponse>> response = new APIResponse<>();
        try {
            List<UserTestResponse> userTestResponse = userTestService.getUsersForTest(testId);
            response = APIResponse.success(200, "User test information", userTestResponse);
        } catch (Exception e) {
            response = APIResponse.fail(500, e.getMessage());
        }
        return response;
    }

    @PostMapping("student")
    public APIResponse<UserTestResponse> addTestForUser(@RequestBody UserTestRequest entity) {
        APIResponse<UserTestResponse> response = new APIResponse<>();
        try {
            String userId = entity.getUserId();
            Long testId = entity.getTestId();
            Double score = -1.0;

            UserTestResponse userTestResponse = userTestService.addTestForUser(userId, testId, score);
            response = APIResponse.success(201, "User test created successfully", userTestResponse);
        } catch (Exception e) {
            response = APIResponse.fail(400, e.getMessage());
        }
        return response;
    }

    @PutMapping("student")
    public APIResponse<UserTestResponse> updateScore(@RequestBody UserTestRequest entity) {
        APIResponse<UserTestResponse> response = new APIResponse<>();
        try {
            String userId = entity.getUserId();
            Long testId = entity.getTestId();
            Double newScore = entity.getScore();

            UserTestResponse userTestResponse = userTestService.updateScore(userId, testId, newScore);
            response = APIResponse.success(200, "User test updated successfully", userTestResponse);
        } catch (Exception e) {
            response = APIResponse.fail(400, e.getMessage());
        }
        return response;
    }
    
}
