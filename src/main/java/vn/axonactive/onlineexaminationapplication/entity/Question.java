package vn.axonactive.onlineexaminationapplication.entity;

import java.io.Serializable;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "questions")
public class Question extends Auditable implements Serializable{
    private static final long serialVersionUID = 1L;

    @Id
    @Column
    @GeneratedValue(strategy=GenerationType.AUTO)
    private Long Id;

    @Column(name = "question_text", nullable = false)
    @NotBlank(message = "Question text không được để trống")
    private String questionText;

    @Column(name = "question_type")
    private String questionType;  // E.g., "multiple-choice", "true/false", etc.

    @Column(name = "choice_a")
    private String choiceA;

    @Column(name = "choice_b")
    private String choiceB;

    @Column(name = "choice_c")
    private String choiceC;

    @Column(name = "choice_d")
    private String choiceD;

    @Column(name = "correct_answer", nullable = false)
    @NotBlank(message = "Correct answer không được để trống")
    private String correctAnswer;

    @Column(name = "score")
    private Double score;
}
