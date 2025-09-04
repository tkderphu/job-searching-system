package site.viosmash.dal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import site.viosmash.dal.dataobject.Application;

public interface ApplicationRepository extends JpaRepository<Application, Long> {
}
