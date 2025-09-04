package site.viosmash.dal.dataobject.notify.mail;

import jakarta.persistence.*;
import lombok.Data;
import site.viosmash.dal.dataobject.User;

import java.time.LocalDateTime;

/**
 * @author Nguyen Quang Phu
 * @since 04/09/2025
 */
@Entity
@Data
@Table(name = "mailMessages")
public class MailMessage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String body;

    private String title;

    private String fromMail;
    private String toMail;


    private LocalDateTime createdAt = LocalDateTime.now();

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
