package poly.sec.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import poly.sec.entity.User;

public interface UserDAO extends JpaRepository<User, String> {}

