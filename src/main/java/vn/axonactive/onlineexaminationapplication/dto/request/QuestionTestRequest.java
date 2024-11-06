package vn.axonactive.onlineexaminationapplication.dto.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public class QuestionTestRequest {
    @NotBlank(message = "User ID cannot be blank")
    private Long questionId;
    
    @NotNull(message = "Test ID cannot be null")
    private Long testId;
}
