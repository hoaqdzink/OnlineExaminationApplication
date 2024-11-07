package vn.axonactive.onlineexaminationapplication.service.implement;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import vn.axonactive.onlineexaminationapplication.dto.response.UserTestResponse;
import vn.axonactive.onlineexaminationapplication.entity.Test;
import vn.axonactive.onlineexaminationapplication.entity.User;
import vn.axonactive.onlineexaminationapplication.entity.UserTest;
import vn.axonactive.onlineexaminationapplication.repository.TestRepository;
import vn.axonactive.onlineexaminationapplication.repository.UserRepository;
import vn.axonactive.onlineexaminationapplication.repository.UserTestRepository;
import vn.axonactive.onlineexaminationapplication.service.UserTestService;

@Service
public class UserTestImplement implements UserTestService {

    @Autowired
    private UserTestRepository userTestRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TestRepository testRepository;

    @Override
    @PreAuthorize("hasRole('STUDENT')")
    public List<UserTestResponse> getTestsForUser(String userId) {
        List<UserTest> tests = userTestRepository.findByUserId(userId);
        return tests.stream()
                .map(this::convertToUserTestResponse)
                .collect(Collectors.toList());
    }

    @Override
    @PreAuthorize("hasRole('ADMIN') or hasRole('TEACHER')")
    public UserTestResponse addTestForUser(String userId, Long testId, Double score) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Test test = testRepository.findById(testId)
                .orElseThrow(() -> new RuntimeException("Test not found"));

        UserTest userTest = UserTest.builder()
                .user(user)
                .test(test)
                .score(score)
                .build();
        
        userTestRepository.save(userTest);

        return convertToUserTestResponse(userTest);
    }

    @Override
    public List<UserTestResponse> getUsersForTest(Long testId) {
        List<UserTest> users = userTestRepository.findByTestId(testId);
        return users.stream()
                .map(this::convertToUserTestResponse)
                .collect(Collectors.toList());
    }

    @Override
    public UserTestResponse updateScore(String userId, Long testId, Double newScore) {
        UserTest userTest = userTestRepository.findByUserIdAndTestId(userId, testId);
        
        System.out.println(userTest);

        if (userTest == null) {
            throw new RuntimeException("User test not found");
        }

        userTest.setScore(newScore);
        userTestRepository.save(userTest);

        return convertToUserTestResponse(userTest);
    }

    public UserTestResponse convertToUserTestResponse(UserTest userTest) {
        return UserTestResponse.builder()
                .userId(userTest.getUser().getId())
                .testId(userTest.getTest().getId())
                .score(userTest.getScore())
                .username(userTest.getUser().getUsername())
                .fullName(userTest.getUser().getFullname())
                .testTitle(userTest.getTest().getTitle())
                .testStartTime(userTest.getTest().getStartTime())
                .testDuration(userTest.getTest().getDuration())
                .build();
    }

}
