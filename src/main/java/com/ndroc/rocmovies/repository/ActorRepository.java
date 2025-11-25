package com.ndroc.rocmovies.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.ndroc.rocmovies.entity.Actor;

@Repository
public interface ActorRepository extends JpaRepository<Actor, Integer> {
}
