package com.dantruong.seesionidsecurity.repository;

import com.dantruong.seesionidsecurity.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Integer> {
}
