package site.viosmash.dal.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import site.viosmash.dal.dataobject.Recruiter;

public interface RecruiterRepository extends JpaRepository<Recruiter, Long> {
    Page<Recruiter> findAllByCompanyId(Long companyId, Pageable of);
}
