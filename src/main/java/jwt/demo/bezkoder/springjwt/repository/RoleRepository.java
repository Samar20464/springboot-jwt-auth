package jwt.demo.bezkoder.springjwt.repository;

import jwt.demo.bezkoder.springjwt.models.ERole;
import jwt.demo.bezkoder.springjwt.models.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface RoleRepository extends JpaRepository<Role,Long> {
    Optional<Role> findByName(ERole name);
}
