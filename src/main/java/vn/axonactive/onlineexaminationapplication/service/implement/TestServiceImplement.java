package vn.axonactive.onlineexaminationapplication.service.implement;

import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.core.Authentication;
import vn.axonactive.onlineexaminationapplication.entity.QuestionTest;
import vn.axonactive.onlineexaminationapplication.entity.User;
import org.springframework.stereotype.Service;

import jakarta.persistence.EntityNotFoundException;
import vn.axonactive.onlineexaminationapplication.dto.request.TestRequest;
import vn.axonactive.onlineexaminationapplication.dto.response.TestResponse;
import vn.axonactive.onlineexaminationapplication.dto.response.UserResponse;
import vn.axonactive.onlineexaminationapplication.entity.Test;
import vn.axonactive.onlineexaminationapplication.entity.UserTest;
import vn.axonactive.onlineexaminationapplication.repository.QuestionTestRepository;
import vn.axonactive.onlineexaminationapplication.repository.TestRepository;
import vn.axonactive.onlineexaminationapplication.repository.UserTestRepository;
import vn.axonactive.onlineexaminationapplication.service.TestService;

import java.time.format.DateTimeFormatter;

@Service
public class TestServiceImplement implements TestService {

    @Autowired
    private TestRepository testRepository;

    @Autowired
    private UserTestRepository uTestRepository;

    @Autowired
    private QuestionTestRepository questionTestRepository;

    public TestServiceImplement(TestRepository testRepository) {
        this.testRepository = testRepository;
    }

    @Override
    @PreAuthorize("hasRole('TEACHER')")
    public TestResponse createTest(TestRequest test) {
        String userId = getCurrentUserId();
        User creator = User.builder().id(userId).build();
        Test newTest = convertToTest(test, creator);
        newTest = testRepository.save(newTest);
        return convertToTestResponse(newTest);
    }

    @Override
    @PreAuthorize("hasRole('TEACHER')")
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
    @PreAuthorize("hasRole('ADMIN') or hasRole('TEACHER')")
    public TestResponse getTestById(Long id) {
        Test test = testRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Test không tồn tại với ID: " + id));
        return convertToTestResponse(test);
    }

    @Override
    @PreAuthorize("hasRole('ADMIN') or hasRole('TEACHER')")
    public List<TestResponse> getAllTests() {
        List<Test> tests = testRepository.findAll();
        return tests.stream()
                .map(this::convertToTestResponse)
                .toList();
    }

    @Override
    @PreAuthorize("hasRole('ADMIN') or hasRole('TEACHER')")
    public void deleteTestById(Long id) {
        if (!testRepository.existsById(id)) {
            throw new EntityNotFoundException("Test không tồn tại với ID: " + id);
        }

        List<QuestionTest> questionTests = questionTestRepository.getQuestionTestByTestId(id);
        questionTestRepository.deleteAll(questionTests);

        List<UserTest> userTests = uTestRepository.findByTestId(id);
        uTestRepository.deleteAll(userTests);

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

    private String getCurrentUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication.getPrincipal() instanceof Jwt jwt) {
            return jwt.getClaim("Userid");
        }
        throw new RuntimeException("Không thể lấy thông tin người dùng hiện tại");
    }
}
