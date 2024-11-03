package vn.axonactive.onlineexaminationapplication.service.implement;

import java.util.List;

import org.springframework.stereotype.Service;

import jakarta.persistence.EntityNotFoundException;
import vn.axonactive.onlineexaminationapplication.entity.Test;
import vn.axonactive.onlineexaminationapplication.repository.TestRepository;
import vn.axonactive.onlineexaminationapplication.service.TestService;

@Service
public class TestServiceImplement implements TestService {

    private final TestRepository testRepository;

    public TestServiceImplement(TestRepository testRepository) {
        this.testRepository = testRepository;
    }

    @Override
    public Test saveOrUpdateTest(Test test) {
        return testRepository.save(test);
    }

    @Override
    public Test getTestById(String id) {
        return testRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Test không tồn tại với ID: " + id));
    }

    @Override
    public List<Test> getAllTests() {
        return testRepository.findAll();
    }

    @Override
    public void deleteTestById(String id) {
        if (!testRepository.existsById(id)) {
            throw new EntityNotFoundException("Test không tồn tại với ID: " + id);
        }
        testRepository.deleteById(id);
    }
}
