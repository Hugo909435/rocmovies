package com.ndroc.rocmovies.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.ndroc.rocmovies.entity.Movie;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Integer> {
}
