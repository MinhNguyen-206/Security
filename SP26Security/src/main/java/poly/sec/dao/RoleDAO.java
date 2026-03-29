package poly.sec.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import poly.sec.entity.Role;

public interface RoleDAO extends JpaRepository<Role, String> {}
