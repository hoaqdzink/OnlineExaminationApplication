package vn.axonactive.onlineexaminationapplication.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.io.Serializable;
import java.util.Set;
import java.io.Serializable;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "user")
public class User extends Auditable implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @NotBlank(message = "ID không được để trống")
    private String id;

    @Column(name = "username", nullable = false, unique = true)
    @NotBlank(message = "Tên đăng nhập không được để trống")
    @Size(min = 3, max = 50, message = "Tên đăng nhập phải từ 3 đến 50 ký tự")
    private String username;

    @Column(name = "password", nullable = false)
    @NotBlank(message = "Mật khẩu không được để trống")
    @Size(min = 6, message = "Mật khẩu phải có ít nhất 6 ký tự")
    private String password;

    @Column(name = "fullname")
    @NotBlank(message = "Họ và tên không được để trống")
    @Size(max = 100, message = "Họ và tên không được vượt quá 100 ký tự")
    private String fullname;

    @Column(name = "gender")
    @NotBlank(message = "Giới tính không được để trống")
    private Boolean gender;

    @Column(name = "address")
    @Size(max = 255, message = "Địa chỉ không được vượt quá 255 ký tự")
    private String address;

    @Column(name = "phone")
    @NotBlank(message = "Số điện thoại không được để trống")
    @Pattern(regexp = "^[0-9]{10,15}$", message = "Số điện thoại phải chứa từ 10 đến 15 chữ số")
    private String phone;

    @Column(name = "email", unique = true)
    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email không đúng định dạng")
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(name = "role")
    @NotNull(message = "Vai trò không được để trống")
    private Role role;

    @ManyToMany
    @JoinTable(
        name = "user_test",
        joinColumns = @JoinColumn(name = "user_id"),
        inverseJoinColumns = @JoinColumn(name = "test_id")
    )
    private Set<Test> tests;
}
