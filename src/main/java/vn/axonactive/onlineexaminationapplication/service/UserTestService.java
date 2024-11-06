package vn.axonactive.onlineexaminationapplication.service;

import java.util.List;

import vn.axonactive.onlineexaminationapplication.dto.response.UserTestResponse;

public interface UserTestService {

    List<UserTestResponse> getTestsForUser(String userId);

    UserTestResponse addTestForUser(String userId, Long testId, Double score);

    List<UserTestResponse> getUsersForTest(Long testId);

    UserTestResponse updateScore(String userId, Long testId, Double newScore);

}