package vn.axonactive.onlineexaminationapplication.dto.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.validation.constraints.*;
import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public class UserTestRequest {

    @NotBlank(message = "User ID cannot be blank")
    private String userId;
    
    @NotNull(message = "Test ID cannot be null")
    private Long testId;
    
    @NotNull(message = "Score cannot be null")
    @Min(value = 0, message = "Score must be at least 0")
    @Max(value = 10, message = "Score must be at most 10")
    private Double score;
}
