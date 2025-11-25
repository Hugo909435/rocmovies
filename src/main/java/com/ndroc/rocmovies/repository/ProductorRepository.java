package com.ndroc.rocmovies.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.ndroc.rocmovies.entity.Productor;

@Repository
public interface ProductorRepository extends JpaRepository<Productor, Integer> {
}
