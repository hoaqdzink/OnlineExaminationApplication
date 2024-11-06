package vn.axonactive.onlineexaminationapplication.service.implement;

import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

import vn.axonactive.onlineexaminationapplication.entity.User;
import org.springframework.stereotype.Service;

import jakarta.persistence.EntityNotFoundException;
import vn.axonactive.onlineexaminationapplication.dto.request.TestRequest;
import vn.axonactive.onlineexaminationapplication.dto.response.TestResponse;
import vn.axonactive.onlineexaminationapplication.dto.response.UserResponse;
import vn.axonactive.onlineexaminationapplication.entity.Test;
import vn.axonactive.onlineexaminationapplication.repository.TestRepository;
import vn.axonactive.onlineexaminationapplication.service.TestService;

import java.time.format.DateTimeFormatter;

@Service
public class TestServiceImplement implements TestService {

    private final TestRepository testRepository;

    public TestServiceImplement(TestRepository testRepository) {
        this.testRepository = testRepository;
    }

    @Override
    public TestResponse createTest(TestRequest test) {
        User creator = User.builder().id("AD732793").build();
        Test newTest = convertToTest(test, creator);
        newTest = testRepository.save(newTest);
        return convertToTestResponse(newTest);
    }

    @Override
    public TestResponse updateTest(Long id, TestRequest test) {
        Test updatedTest = testRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Test không tồn tại với ID: " + id));

        updateFieldIfNotNull(test.getTitle(), updatedTest::setTitle);
        updateFieldIfNotNull(test.getDescription(), updatedTest::setDescription);
        updateFieldIfNotNull(test.getPasscode(), updatedTest::setPasscode);
        updateFieldIfNotNull(test.getStartTime(), updatedTest::setStartTime);
        updateFieldIfNotNull(test.getDuration(), updatedTest::setDuration);
        
        updatedTest = testRepository.save(updatedTest);
        return convertToTestResponse(updatedTest);
    }

    @Override
    public TestResponse getTestById(Long id) {
        Test test = testRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Test không tồn tại với ID: " + id));
        return convertToTestResponse(test);
    }

    @Override
    public List<TestResponse> getAllTests() {
        List<Test> tests = testRepository.findAll();
        return tests.stream()
                .map(this::convertToTestResponse)
                .toList();
    }

    @Override
    public void deleteTestById(Long id) {
        if (!testRepository.existsById(id)) {
            throw new EntityNotFoundException("Test không tồn tại với ID: " + id);
        }
        testRepository.deleteById(id);
    }

    private Test convertToTest(TestRequest testRequest, User createdBy) {
        return Test.builder()
                .title(testRequest.getTitle())
                .description(testRequest.getDescription())
                .passcode(testRequest.getPasscode())
                .creator(createdBy)
                .startTime(testRequest.getStartTime())
                .duration(testRequest.getDuration())
                .build();
    }

    private TestResponse convertToTestResponse(Test test) {
        // Assuming this is part of the method where the error occurs
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String formattedStartTime = test.getStartTime().format(formatter);
        return TestResponse.builder()
                .id(test.getId())
                .title(test.getTitle())
                .description(test.getDescription())
                .passcode(test.getPasscode())
                .creator(UserResponse.builder()
                        .id(test.getCreator().getId())
                        .username(test.getCreator().getUsername())
                        .fullname(test.getCreator().getFullname())
                        .role(test.getCreator().getRole())
                        .build())
                .startTime(formattedStartTime)
                .duration(test.getDuration())
                .build();
    }

    private <T> void updateFieldIfNotNull(T value, Consumer<T> setter) {
        Optional.ofNullable(value).ifPresent(setter);
    }
}
