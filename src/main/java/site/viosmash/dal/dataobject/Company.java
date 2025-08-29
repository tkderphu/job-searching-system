package site.viosmash.dal.dataobject;

import jakarta.persistence.*;
import lombok.Data;

@Table(name = "companies")
@Entity
@Data
public class Company {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String url;
    private int minSize;
    private int maxSize;

    private String address;

    @Column(columnDefinition = "TEXT")
    private String description;
}
