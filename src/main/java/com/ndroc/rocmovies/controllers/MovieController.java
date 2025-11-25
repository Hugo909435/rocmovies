package com.ndroc.rocmovies.controllers;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.ndroc.rocmovies.entity.Movie;
import com.ndroc.rocmovies.service.IMovieService;

import jakarta.validation.Valid;

@Controller
public class MovieController {

    private final IMovieService movieService;

    @Autowired
    public MovieController(@Qualifier("movieService1") IMovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping("/movies")
    @org.springframework.web.bind.annotation.ResponseBody
    public List<Movie> allMovies() {
        return movieService.getListMovies();
    }

    @GetMapping("/movie/{id}")
        public ResponseEntity<?> oneMovie(@PathVariable long id) {
            return movieService.getMovieById(id)
                    .<ResponseEntity<?>>map(ResponseEntity::ok)
                    .orElseGet(() -> ResponseEntity.status(404)
                            .body("le film numéro "+id+" n'existe pas"));
        }

    @GetMapping("/movie")
    @org.springframework.web.bind.annotation.ResponseBody
    public List<Movie> getMoviesByStyle(@RequestParam(required = false) String style) {
        if (style == null || style.isEmpty()) {
            return movieService.getListMovies();
        }
        return movieService.getListMovies().stream()
            .filter(m -> m.getStyle() != null &&
                    m.getStyle().getStyleName().equalsIgnoreCase(style))
            .collect(Collectors.toList());
    }

    @PostMapping("/movie")
    @org.springframework.web.bind.annotation.ResponseBody
    public ResponseEntity<?> createMovie(@Valid @RequestBody Movie movie) {
        movieService.addMovie(movie);
        return ResponseEntity.status(201).body("film créé");
    }
}
