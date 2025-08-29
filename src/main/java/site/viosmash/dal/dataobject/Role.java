package site.viosmash.dal.dataobject;

import jakarta.persistence.*;
import lombok.Data;
import site.viosmash.constants.RoleTypeEnum;

@Data
@Entity
@Table(name = "roles")
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String name;

    @Enumerated(EnumType.STRING)
    private RoleTypeEnum roleType;

    private Boolean defaultRole = false;
}
