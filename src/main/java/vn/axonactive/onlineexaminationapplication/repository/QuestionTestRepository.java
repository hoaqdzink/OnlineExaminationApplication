package vn.axonactive.onlineexaminationapplication.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import vn.axonactive.onlineexaminationapplication.entity.QuestionTest;

public interface QuestionTestRepository extends JpaRepository<QuestionTest, Long> {
    List<QuestionTest> getQuestionTestByQuestionId(Long questionId);



    List<QuestionTest> getQuestionTestByTestId(Long testId);
    
    @Query("SELECT qt FROM QuestionTest qt WHERE qt.question.id = ?1 AND qt.test.id = ?2")
    QuestionTest getQuestionTestByQuestionIdAndTestId(Long questionId, Long testId);
}
