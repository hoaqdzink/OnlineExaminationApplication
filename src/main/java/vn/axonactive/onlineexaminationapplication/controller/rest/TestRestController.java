package vn.axonactive.onlineexaminationapplication.controller.rest;

import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import vn.axonactive.onlineexaminationapplication.constant.*;
import vn.axonactive.onlineexaminationapplication.dto.response.APIResponse;
import vn.axonactive.onlineexaminationapplication.entity.Test;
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

    @PostMapping
    public APIResponse<Test> createTest(@Valid @RequestBody Test test) {
        try {
            Test newTest = testService.saveOrUpdateTest(test);
            return APIResponse.success(201, "Create test successfully", newTest);
        } catch (Exception e) {
            return APIResponse.fail(400, "Create test failed", e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public APIResponse<Test> getTestById(@PathVariable String id) {
        try {
            Test test = testService.getTestById(id);
            return APIResponse.success(200, "Get test succesfully", test);
        } catch (Exception e) {
            return APIResponse.fail(404, "Test not found", e.getMessage());
        }
    }

    @GetMapping
    public APIResponse<List<Test>> getAllTests() {
        try {
            List<Test> tests = testService.getAllTests();
            return APIResponse.success(200, "Get all tests successfully", tests);
        } catch (Exception e) {
            return APIResponse.fail(404, "Tests not found", e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public APIResponse<Test> updateTest(@PathVariable String id, @Valid @RequestBody Test testDetails) {
        try {
            Test test = testService.getTestById(id);
            test.setTitle(testDetails.getTitle());
            test.setDescription(testDetails.getDescription());
            test.setPasscode(testDetails.getPasscode());
            test.setCreatedBy(testDetails.getCreatedBy());
            Test updatedTest = testService.saveOrUpdateTest(test);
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
