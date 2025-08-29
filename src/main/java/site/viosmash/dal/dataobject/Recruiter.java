package site.viosmash.dal.dataobject;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "recruiters")
public class Recruiter {
    /**
     * user id
     */
    @Id
    private Long id;

    @ManyToOne
    @JoinColumn(name = "company_id")
    private Company company;

    @Enumerated(EnumType.STRING)
    private Position position;

    public static enum Position {
        ADMIN,
        MEMBER
    }
}
