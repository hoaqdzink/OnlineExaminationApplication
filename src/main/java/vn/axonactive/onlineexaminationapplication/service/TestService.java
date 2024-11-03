package vn.axonactive.onlineexaminationapplication.service;

import java.util.List;

import vn.axonactive.onlineexaminationapplication.entity.Test;

public interface TestService {
    Test saveOrUpdateTest(Test test);
    Test getTestById(String id);
    List<Test> getAllTests();
    void deleteTestById(String id);
}
