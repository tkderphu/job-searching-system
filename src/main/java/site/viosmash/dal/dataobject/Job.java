package site.viosmash.dal.dataobject;

import jakarta.persistence.*;
import lombok.Data;
import site.viosmash.utils.JsonObjectConverter;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@Entity
@Table(name = "jobs")
public class Job {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;

    private Float minRange;
    private Float maxRange;
    private String address;
    private Float experience;

    @Column(columnDefinition = "TEXT")
    private String description;


    private int numberOfRecruiting;
    private String position;
    private String education;
    private String workingForm;

    @Convert(converter = JsonObjectConverter.class)
    private Map<String, String> otherRequirements;

    private LocalDateTime dueDate;

    @ManyToOne
    @JoinColumn(name = "recruiter_id")
    private Recruiter recruiter;

    @ManyToOne
    @JoinColumn(name = "company_id")
    private Company company;
}
