package com.ndroc.rocmovies.service;

import java.util.List;
import java.util.Optional;

import com.ndroc.rocmovies.entity.Movie;

public interface IMovieService {

    List<Movie> getListMovies();

    Optional<Movie> getMovieById(long id);

    void addMovie(Movie movie);

    List<Movie> getMoviesBetween(int year1, int year2);
}
