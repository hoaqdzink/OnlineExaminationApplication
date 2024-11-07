package vn.axonactive.onlineexaminationapplication.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.axonactive.onlineexaminationapplication.entity.Authentication;

@Repository
public interface AuthenticationRepository extends JpaRepository<Authentication, String> {
    void deleteByAccessToken(String accessToken);
}
