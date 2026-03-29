package poly.sec.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import poly.sec.entity.UserRole;

public interface UserRoleDAO extends JpaRepository<UserRole, Long> {}
