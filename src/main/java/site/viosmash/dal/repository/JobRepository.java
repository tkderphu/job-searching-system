package site.viosmash.dal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import site.viosmash.dal.dataobject.Job;

public interface JobRepository extends JpaRepository<Job, Long> {
}
