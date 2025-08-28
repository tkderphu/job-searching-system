package site.viosmash.dal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import site.viosmash.dal.dataobject.Scope;

public interface ScopeRepository extends JpaRepository<Scope, Long> {
}
