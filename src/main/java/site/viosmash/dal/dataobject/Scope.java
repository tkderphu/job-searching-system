package site.viosmash.dal.dataobject;

import jakarta.persistence.*;
import lombok.Data;

@Table(name = "scopes")
@Data
public class Scope {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String name;
}
