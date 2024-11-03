package vn.axonactive.onlineexaminationapplication.service.implement;

import java.util.List;

import vn.axonactive.onlineexaminationapplication.entity.Test;
import vn.axonactive.onlineexaminationapplication.service.TestService;

public class TestServiceImplement implements TestService {

    @Override
    public Test saveOrUpdateTest(Test test) {
        throw new UnsupportedOperationException("Unimplemented method 'saveOrUpdateTest'");
    }

    @Override
    public Test getTestById(String id) {
        throw new UnsupportedOperationException("Unimplemented method 'getTestById'");
    }

    @Override
    public List<Test> getAllTests() {
        throw new UnsupportedOperationException("Unimplemented method 'getAllTests'");
    }

    @Override
    public void deleteTestById(String id) {
        throw new UnsupportedOperationException("Unimplemented method 'deleteTestById'");
    }
}
