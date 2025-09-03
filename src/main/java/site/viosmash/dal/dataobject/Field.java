package site.viosmash.dal.dataobject;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "fields")
public class Field {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;
}
