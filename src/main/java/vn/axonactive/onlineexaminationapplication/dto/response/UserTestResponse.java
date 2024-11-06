package vn.axonactive.onlineexaminationapplication.dto.response;

import java.io.Serializable;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonIgnoreProperties
public class UserTestResponse implements Serializable {
    private String userId;
    private Long testId;
    private Double score;
    
    // Nested user information
    private String username;
    private String fullName;
    
    // Nested test information
    private String testTitle;
    private LocalDateTime testStartTime;
    private Integer testDuration;
}
