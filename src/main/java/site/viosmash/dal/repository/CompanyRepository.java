package site.viosmash.dal.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import site.viosmash.dal.dataobject.Company;

public interface CompanyRepository extends JpaRepository<Company, Long> {

    Page<Company> findAllByName(String name, Pageable pageable);
}
