package vn.axonactive.onlineexaminationapplication.dto.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public class QuestionRequest {
    @NotBlank(message = "Question text không được để trống")
    @Size(max = 500, message = "Question text không được vượt quá 500 ký tự")
    private String questionText;

    @NotBlank(message = "Question type không được để trống")
    private String questionType;

    @Size(max = 255, message = "Choice A không được vượt quá 255 ký tự")
    private String choiceA;

    @Size(max = 255, message = "Choice B không được vượt quá 255 ký tự")
    private String choiceB;

    @Size(max = 255, message = "Choice C không được vượt quá 255 ký tự")
    private String choiceC;

    @Size(max = 255, message = "Choice D không được vượt quá 255 ký tự")
    private String choiceD;

    @NotBlank(message = "Correct answer không được để trống")
    private String correctAnswer;

    private Double score;
}
