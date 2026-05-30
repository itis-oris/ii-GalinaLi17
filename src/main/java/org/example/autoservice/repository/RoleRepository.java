package org.example.autoservice.repository;

import org.example.autoservice.entity.Role;
import org.example.autoservice.entity.RoleName;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(RoleName name);
}