package site.viosmash.dal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import site.viosmash.dal.dataobject.Resource;

public interface ResourceRepository extends JpaRepository<Resource, Long> {
}
