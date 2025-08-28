package site.viosmash.dal.dataobject;

import jakarta.persistence.*;
import lombok.Data;

@MappedSuperclass
@Entity
@Data
public abstract class BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Boolean markAsDeleted = false;
}
