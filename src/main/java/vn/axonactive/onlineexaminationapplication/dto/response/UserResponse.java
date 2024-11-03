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
    private String id;
    private String fullname;
    private String username;
    private Boolean gender;
    private String address;
    private String phone;
    private String email;
    private String role;
}
