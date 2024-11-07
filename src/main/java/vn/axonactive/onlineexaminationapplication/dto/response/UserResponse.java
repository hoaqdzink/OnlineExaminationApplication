package vn.axonactive.onlineexaminationapplication.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;
import vn.axonactive.onlineexaminationapplication.entity.Role;
import vn.axonactive.onlineexaminationapplication.entity.User;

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
    private Role role;

    public static UserResponse fromUser(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .fullname(user.getFullname())
                .username(user.getUsername())
                .gender(user.getGender())
                .address(user.getAddress())
                .phone(user.getPhone())
                .email(user.getEmail())
                .role(user.getRole())
                .build();
    }
}
