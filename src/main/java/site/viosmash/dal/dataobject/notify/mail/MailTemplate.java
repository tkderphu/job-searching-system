package site.viosmash.dal.dataobject.notify.mail;

import jakarta.persistence.*;
import lombok.Data;
import site.viosmash.dal.dataobject.User;
import site.viosmash.utils.JsonObjectConverter;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * @author Nguyen Quang Phu
 * @since 04/09/2025
 */
@Data
@Entity
@Table(name = "mailTemplates")
public class MailTemplate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    private String content;

    @Convert(converter = JsonObjectConverter.class)
    private List<String> parameters;

    private LocalDateTime createdAt = LocalDateTime.now();

    @Convert(converter = JsonObjectConverter.class)
    private Set<Long> shareAmongUsers;
}
