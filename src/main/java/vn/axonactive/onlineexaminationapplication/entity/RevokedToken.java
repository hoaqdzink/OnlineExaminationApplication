package vn.axonactive.onlineexaminationapplication.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.util.Date;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name="revoked_token")
public class RevokedToken extends Auditable{

    @Id
    private String id;

    @Column(name = "access_token")
    private String accessToken;
}
