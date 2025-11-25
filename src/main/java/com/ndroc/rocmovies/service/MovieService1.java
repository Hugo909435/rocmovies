package com.ndroc.rocmovies.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ndroc.rocmovies.entity.Movie;
import com.ndroc.rocmovies.repository.MovieRepository;

@Service
public class MovieService1 implements IMovieService {

    private final MovieRepository movieRepository;

    public MovieService1(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
        System.out.println("Création du service MovieService1");
    }

    @Override
    public List<Movie> getListMovies() {
        return movieRepository.findAll();
    }

    @Override
    public Optional<Movie> getMovieById(long id) {
        return getListMovies().stream()
            .filter(m -> m.getIdMovie() == id)
            .findFirst();
    }

    @Override
    public void addMovie(Movie movie) {
        movieRepository.save(movie);
    }

    @Override
    public List<Movie> getMoviesBetween(int year1, int year2) {
        int minYear = Math.min(year1, year2);
        int maxYear = Math.max(year1, year2);

        return getListMovies().stream()
            .filter(movie -> movie.getProductionYear() >= minYear
                && movie.getProductionYear() <= maxYear)
            .collect(Collectors.toList());
    }
}
