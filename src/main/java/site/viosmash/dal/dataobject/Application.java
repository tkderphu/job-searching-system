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

    private Job job;

    private User user;

    private String introduction;

    private String cvUrl;

    public ApplicationStatus status;

    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime modifiedAt;

    public static enum ApplicationStatus {
        PENDING,
        SAW,
    }
}
