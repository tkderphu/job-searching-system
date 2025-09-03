package site.viosmash.dal.dataobject;

import jakarta.persistence.*;
import lombok.Data;

/**
 * @author Nguyen Quang Phu
 * @since 03/09/2025
 */
@Table(name = "companyFields")
@Entity
@Data
public class CompanyField {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "company_id")
    private Company company;

    @ManyToOne
    @JoinColumn(name = "field_id")
    private Field field;
}
