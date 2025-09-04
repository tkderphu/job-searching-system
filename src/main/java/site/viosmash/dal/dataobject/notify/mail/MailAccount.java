package site.viosmash.dal.dataobject.notify.mail;

import jakarta.persistence.*;
import lombok.Data;
import site.viosmash.dal.dataobject.User;
import site.viosmash.utils.JsonObjectConverter;

import java.util.List;
import java.util.Set;

/**
 * @author Nguyen Quang Phu
 * @since 04/09/2025
 */
@Data
@Entity
@Table(name = "mailAccounts")
public class MailAccount {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @Column(unique = true)
    private String username;
    private String password;
    private Boolean enableSsl;
    private Boolean enableAuth;

    @Convert(converter = JsonObjectConverter.class)
    private Set<Long> shareAmongUsers;

}
