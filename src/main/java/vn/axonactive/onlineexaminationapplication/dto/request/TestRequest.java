package vn.axonactive.onlineexaminationapplication.dto.request;

import java.time.LocalDateTime;

import org.hibernate.validator.constraints.Length;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public class TestRequest {
    @NotBlank(message = "Title không được để trống")
    private String title;
    
    @Length(min = 0, max = 255, message = "Description không được vượt quá 255 ký tự")
    private String description;
    
    @NotBlank(message = "Passcode không được để trống")
    private String passcode;

    @NotBlank(message = "ID của người tạo không được để trống")
    private String creatorId; 

    @NotNull(message = "Thời gian bắt đầu không được để trống")
    private LocalDateTime startTime;

    @NotNull(message = "Thời lượng không được để trống")
    @Min(value = 1, message = "Thời lượng phải ít nhất là 1 phút")
    private Integer duration;
}
