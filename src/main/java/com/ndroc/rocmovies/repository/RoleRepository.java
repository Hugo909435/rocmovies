package com.ndroc.rocmovies.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.ndroc.rocmovies.entity.Role;

@Repository
public interface RoleRepository extends JpaRepository<Role, Integer> {
}
