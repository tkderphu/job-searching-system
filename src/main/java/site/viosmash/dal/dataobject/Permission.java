package site.viosmash.dal.dataobject;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Table(name = "permission")
@Entity
public class Permission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "scope_id")
    private Scope scope;

    @ManyToOne
    @JoinColumn(name = "resource_id")
    private Resource resource;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    private Long expires;



    @Transient
    @JsonIgnore
    public Boolean isAllowed() {
        if(expires == null) return true;
        if(System.currentTimeMillis() > expires) {
            return false;
        }
        return true;
    }
}
