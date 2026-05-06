package br.com.gastrohub.repository;

import br.com.gastrohub.entity.Role;
import br.com.gastrohub.entity.RoleName;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByRoleName(RoleName roleName);
}
