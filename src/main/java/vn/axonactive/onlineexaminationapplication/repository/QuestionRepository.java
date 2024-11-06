package vn.axonactive.onlineexaminationapplication.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import vn.axonactive.onlineexaminationapplication.entity.Question;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Long> {
}
