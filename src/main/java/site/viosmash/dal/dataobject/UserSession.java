package site.viosmash.dal.dataobject;

import jakarta.persistence.*;
import lombok.Data;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

@Data
@Table(name = "userSessions")
@Entity
@Accessors(chain = true)
public class UserSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    private LocalDateTime loggedInAt;

    @Column(unique = true)
    private String refreshTokenId;
    private Boolean revoked;
}
