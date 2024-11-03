package vn.axonactive.onlineexaminationapplication.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.axonactive.onlineexaminationapplication.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, String> {
}
