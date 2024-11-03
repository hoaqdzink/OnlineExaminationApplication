package vn.axonactive.onlineexaminationapplication.controller.rest;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import vn.axonactive.onlineexaminationapplication.constant.*;
import vn.axonactive.onlineexaminationapplication.dto.request.TestRequest;
import vn.axonactive.onlineexaminationapplication.dto.response.APIResponse;
import vn.axonactive.onlineexaminationapplication.dto.response.TestResponse;
import vn.axonactive.onlineexaminationapplication.service.TestService;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping(Common.API_PATH + Common.API_VERSION + "/tests")
public class TestRestController {
    private final TestService testService;

    public TestRestController(TestService testService) {
        this.testService = testService;
    }

    @PostMapping("/test")
    public APIResponse<TestResponse> createTest(@Valid @RequestBody TestRequest test) {
        try {
            TestResponse newTest = testService.createTest(test);
            return APIResponse.success(HttpStatus.CREATED.value(), "Create test successfully", newTest);
        } catch (Exception e) {
            return APIResponse.fail(400, "Create test failed", e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public APIResponse<TestResponse> getTestById(@PathVariable String id) {
        try {
            TestResponse test = testService.getTestById(id);
            return APIResponse.success(200, "Get test succesfully", test);
        } catch (Exception e) {
            return APIResponse.fail(404, "Test not found", e.getMessage());
        }
    }

    @GetMapping
    public APIResponse<List<TestResponse>> getAllTests() {
        try {
            List<TestResponse> tests = testService.getAllTests();
            return APIResponse.success(200, "Get all tests successfully", tests);
        } catch (Exception e) {
            return APIResponse.fail(404, "Tests not found", e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public APIResponse<TestResponse> updateTest(@PathVariable String id, @Valid @RequestBody TestRequest testDetails) {
        try {
            TestResponse updatedTest = testService.updateTest(id, testDetails);
            return APIResponse.success(200, "Update test successfully", updatedTest);
        } catch (Exception e) {
            return APIResponse.fail(400, "Update test failed", e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public APIResponse<Void> deleteTest(@PathVariable String id) {
        try {
            testService.deleteTestById(id);
            return APIResponse.success(200, "Delete test successfully", null);
        } catch (Exception e) {
            return APIResponse.fail(400, "Delete test failed", e.getMessage());
        }
    }
}
