package site.viosmash.dal.dataobject;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "applications")
public class Application{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "job_id")
    private Job job;


    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    private String introduction;

    private String cvUrl;

    @Enumerated(EnumType.STRING)
    public ApplicationStatus status;

    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime modifiedAt;

    public static enum ApplicationStatus {
        PENDING,
        SAW,
    }
}
