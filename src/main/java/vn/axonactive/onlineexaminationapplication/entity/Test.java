package vn.axonactive.onlineexaminationapplication.entity;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Set;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "Test")
public class Test extends Auditable implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column
    @NotBlank(message = "ID không được để trống")
    private String id;

    @Column
    @NotBlank(message = "Title không được để trống")
    @Size(max = 100, message = "Title không được vượt quá 100 ký tự")
    private String title;

    @Column
    @Size(max = 255, message = "Description không được vượt quá 255 ký tự")
    private String description;

    @Column
    @Size(min = 6, max = 20, message = "Passcode phải từ 6 đến 20 ký tự")
    private String passcode;

    @Column(name = "start_time")
    @NotNull(message = "Thời gian bắt đầu không được để trống")
    private LocalDateTime startTime;

    @Column(name = "duration")
    @NotNull(message = "Thời lượng không được để trống")
    @Min(value = 1, message = "Thời lượng phải ít nhất là 1 phút")
    private Integer duration; // Duration in minutes

    @ManyToMany(mappedBy = "tests")
    private Set<User> users;

    @ManyToOne
    @JoinColumn(name = "creator_id", referencedColumnName = "id", nullable = false)
    private User creator;
}
