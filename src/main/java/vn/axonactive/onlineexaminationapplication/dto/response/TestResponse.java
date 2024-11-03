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
public class TestResponse implements Serializable {
    private String id;
    private String title;
    private String description;
    private String passcode;
    private UserResponse createdBy;
    private String startTime;
    private Integer duration;
}
