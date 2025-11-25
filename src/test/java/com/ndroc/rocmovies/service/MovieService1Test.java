package com.ndroc.rocmovies.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.ndroc.rocmovies.entity.Movie;
import com.ndroc.rocmovies.entity.Style;
import com.ndroc.rocmovies.repository.MovieRepository;

@ExtendWith(MockitoExtension.class)
class MovieService1Test {

    @Mock
    private MovieRepository movieRepository;

    private MovieService1 movieService;

    @BeforeEach
    void setUp() {
        movieService = new MovieService1(movieRepository);
    }

    private Movie createMovie(int id, String title, String styleName, int year, String reference) {
        Style style = new Style(styleName);
        style.setStyleId(id);
        Movie movie = new Movie(title, style, year, reference);
        movie.setIdMovie(id);
        return movie;
    }

    @Test
    void testGetListMovies_shouldReturnAllMovies() {
        // Arrange
        List<Movie> mockMovies = Arrays.asList(
            createMovie(1, "Cloud Atlas", "SF", 2012, "USA-000001"),
            createMovie(2, "Shutter Island", "THRILLER", 2010, "USA-000002")
        );
        when(movieRepository.findAll()).thenReturn(mockMovies);

        // Act
        List<Movie> result = movieService.getListMovies();

        // Assert
        assertEquals(2, result.size());
        verify(movieRepository, times(1)).findAll();
    }

    @Test
    void testGetMovieById_shouldReturnMovieWhenExists() {
        // Arrange
        List<Movie> mockMovies = Arrays.asList(
            createMovie(1, "Cloud Atlas", "SF", 2012, "USA-000001"),
            createMovie(2, "Shutter Island", "THRILLER", 2010, "USA-000002")
        );
        when(movieRepository.findAll()).thenReturn(mockMovies);

        // Act
        var result = movieService.getMovieById(1L);

        // Assert
        assertTrue(result.isPresent());
        assertEquals("Cloud Atlas", result.get().getTitle());
        verify(movieRepository, times(1)).findAll();
    }

    @Test
    void testGetMovieById_shouldReturnEmptyWhenNotExists() {
        // Arrange
        List<Movie> mockMovies = Arrays.asList(
            createMovie(1, "Cloud Atlas", "SF", 2012, "USA-000001")
        );
        when(movieRepository.findAll()).thenReturn(mockMovies);

        // Act
        var result = movieService.getMovieById(999L);

        // Assert
        assertFalse(result.isPresent());
        verify(movieRepository, times(1)).findAll();
    }

    @Test
    void testAddMovie_shouldCallRepositorySave() {
        // Arrange
        Movie newMovie = createMovie(99, "Test Movie", "ACTION", 2023, "FR-123456");
        when(movieRepository.save(any(Movie.class))).thenReturn(newMovie);

        // Act
        movieService.addMovie(newMovie);

        // Assert
        verify(movieRepository, times(1)).save(newMovie);
    }

    @Test
    void testGetMoviesBetween_shouldReturnMoviesInRange() {
        // Arrange
        List<Movie> mockMovies = Arrays.asList(
            createMovie(1, "The Matrix", "SF", 1999, "USA-000001"),
            createMovie(2, "Inception", "SF", 2010, "USA-000002"),
            createMovie(3, "The Godfather", "ACTION", 1972, "USA-000003"),
            createMovie(4, "Interstellar", "SF", 2014, "USA-000004"),
            createMovie(5, "Pulp Fiction", "ACTION", 1994, "USA-000005")
        );
        when(movieRepository.findAll()).thenReturn(mockMovies);

        // Act
        List<Movie> result = movieService.getMoviesBetween(1990, 2010);

        // Assert
        assertEquals(3, result.size());
        assertTrue(result.stream().anyMatch(m -> m.getTitle().equals("The Matrix")));
        assertTrue(result.stream().anyMatch(m -> m.getTitle().equals("Inception")));
        assertTrue(result.stream().anyMatch(m -> m.getTitle().equals("Pulp Fiction")));
        verify(movieRepository, times(1)).findAll();
    }

    @Test
    void testGetMoviesBetween_shouldHandleReversedYears() {
        // Arrange
        List<Movie> mockMovies = Arrays.asList(
            createMovie(1, "The Matrix", "SF", 1999, "USA-000001"),
            createMovie(2, "Inception", "SF", 2010, "USA-000002")
        );
        when(movieRepository.findAll()).thenReturn(mockMovies);

        // Act - années inversées
        List<Movie> result = movieService.getMoviesBetween(2010, 1990);

        // Assert - devrait fonctionner de la même manière
        assertEquals(2, result.size());
        verify(movieRepository, times(1)).findAll();
    }

    @Test
    void testGetMoviesBetween_shouldReturnEmptyListWhenNoMoviesInRange() {
        // Arrange
        List<Movie> mockMovies = Arrays.asList(
            createMovie(1, "The Matrix", "SF", 1999, "USA-000001"),
            createMovie(2, "Inception", "SF", 2010, "USA-000002")
        );
        when(movieRepository.findAll()).thenReturn(mockMovies);

        // Act
        List<Movie> result = movieService.getMoviesBetween(2020, 2024);

        // Assert
        assertEquals(0, result.size());
        verify(movieRepository, times(1)).findAll();
    }

    @Test
    void testGetMoviesBetween_shouldReturnMoviesForSameYear() {
        // Arrange
        List<Movie> mockMovies = Arrays.asList(
            createMovie(1, "The Matrix", "SF", 1999, "USA-000001"),
            createMovie(2, "Fight Club", "ACTION", 1999, "USA-000002"),
            createMovie(3, "Inception", "SF", 2010, "USA-000003")
        );
        when(movieRepository.findAll()).thenReturn(mockMovies);

        // Act
        List<Movie> result = movieService.getMoviesBetween(1999, 1999);

        // Assert
        assertEquals(2, result.size());
        assertTrue(result.stream().allMatch(m -> m.getProductionYear() == 1999));
        verify(movieRepository, times(1)).findAll();
    }

    @Test
    void testAddMovie() {
        
    }

    @Test
    void testGetListMovies() {
        
    }

    @Test
    void testGetMovieById() {
        
    }

    @Test
    void testGetMoviesBetween() {
        
    }
}
