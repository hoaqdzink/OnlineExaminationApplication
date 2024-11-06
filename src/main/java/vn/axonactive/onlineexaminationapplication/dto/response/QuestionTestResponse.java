package vn.axonactive.onlineexaminationapplication.dto.response;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonIgnoreProperties
public class QuestionTestResponse implements Serializable {
    private Long questionId;
    private Long testId;
    private Double score;
    
    // Nested question information
    private String questionContent;
    private String questionType;
    private String choiceA;
    private String choiceB;
    private String choiceC;
    private String choiceD;
    private String correctAnswer;
    
    // Nested test information
    private String testTitle;
    private String testDescription;
    private Integer testDuration;
}
