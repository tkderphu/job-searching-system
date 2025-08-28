package site.viosmash.dal.dataobject;

import jakarta.persistence.*;
import lombok.Data;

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
}
