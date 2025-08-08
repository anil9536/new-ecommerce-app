package com.anil.new_ecommerce_app.repository;

import com.anil.new_ecommerce_app.entity.AppRole;
import com.anil.new_ecommerce_app.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role,Integer>
{
    Optional<Role> findByRoleName(AppRole appRole);
}
