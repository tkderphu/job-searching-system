package site.viosmash.dal.dataobject;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Table(name = "resourceBasedRoles")
@Entity
public class ResourceBasedRole {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "resource_id")
    private Resource resource;

    @ManyToOne
    @JoinColumn(name = "role_id")
    private Role role;
}
