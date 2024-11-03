package vn.axonactive.onlineexaminationapplication.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

import java.io.Serializable;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonIgnoreProperties
public class UserResponse implements Serializable {
    private String Id;
}
