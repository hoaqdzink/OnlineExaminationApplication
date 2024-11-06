package vn.axonactive.onlineexaminationapplication.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import vn.axonactive.onlineexaminationapplication.entity.UserTest;

@Repository
public interface UserTestRepository extends JpaRepository<UserTest, Long> {
    List<UserTest> findByUserId(String userId);

    List<UserTest> findByTestId(Long testId);

    @Query("SELECT u FROM UserTest u WHERE u.user.Id = :userId AND u.test.Id = :testId")
    UserTest findByUserIdAndTestId(String userId,  Long testId);
}
