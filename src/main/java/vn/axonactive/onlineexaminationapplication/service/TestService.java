package vn.axonactive.onlineexaminationapplication.service;

import java.util.List;

import vn.axonactive.onlineexaminationapplication.dto.request.TestRequest;
import vn.axonactive.onlineexaminationapplication.dto.response.TestResponse;
public interface TestService {
    TestResponse createTest(TestRequest test);
    TestResponse updateTest(Long id, TestRequest test);
    TestResponse getTestById(Long id);
    List<TestResponse> getAllTests();
    void deleteTestById(Long id);
}
