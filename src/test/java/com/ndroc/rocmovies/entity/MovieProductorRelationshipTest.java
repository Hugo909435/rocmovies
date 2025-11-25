package com.ndroc.rocmovies.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MovieProductorRelationshipTest {

    private Productor productor;
    private Style style;

    @BeforeEach
    void setUp() {
        productor = new Productor("Warner Bros");
        style = new Style("Science-Fiction");
        style.setStyleId(1);
    }

    @Test
    void testProductorCanHaveMultipleMovies() {
        // Arrange
        Movie movie1 = new Movie("Matrix", style, 1999, "USA-000001");
        Movie movie2 = new Movie("Inception", style, 2010, "USA-000002");

        // Act
        productor.addMovie(movie1);
        productor.addMovie(movie2);

        // Assert
        assertEquals(2, productor.getMovies().size());
        assertTrue(productor.getMovies().contains(movie1));
        assertTrue(productor.getMovies().contains(movie2));
    }

    @Test
    void testMovieHasProductor() {
        // Arrange
        Movie movie = new Movie("Matrix", style, 1999, "USA-000001");

        // Act
        productor.addMovie(movie);

        // Assert
        assertNotNull(movie.getProductor());
        assertEquals(productor, movie.getProductor());
        assertEquals("Warner Bros", movie.getProductor().getName());
    }

    @Test
    void testAddMovieSetsBidirectionalRelationship() {
        // Arrange
        Movie movie = new Movie("Matrix", style, 1999, "USA-000001");

        // Act
        productor.addMovie(movie);

        // Assert - vérifier la relation bidirectionnelle
        assertEquals(productor, movie.getProductor());
        assertTrue(productor.getMovies().contains(movie));
    }

    @Test
    void testRemoveMovieBreaksBidirectionalRelationship() {
        // Arrange
        Movie movie = new Movie("Matrix", style, 1999, "USA-000001");
        productor.addMovie(movie);

        // Act
        productor.removeMovie(movie);

        // Assert - vérifier que la relation est cassée des deux côtés
        assertNull(movie.getProductor());
        assertFalse(productor.getMovies().contains(movie));
        assertEquals(0, productor.getMovies().size());
    }

    @Test
    void testProductorCanHaveNoMovies() {
        // Assert
        assertNotNull(productor.getMovies());
        assertEquals(0, productor.getMovies().size());
    }

    @Test
    void testMovieCanHaveNullProductor() {
        // Arrange
        Movie movie = new Movie("Independent Film", style, 2020, "USA-000003");

        // Assert
        assertNull(movie.getProductor());
    }

    @Test
    void testSetProductorDirectly() {
        // Arrange
        Movie movie = new Movie("Matrix", style, 1999, "USA-000001");

        // Act
        movie.setProductor(productor);

        // Assert
        assertEquals(productor, movie.getProductor());
        // Note: setProductor ne met pas à jour automatiquement la liste du producteur
        // C'est pourquoi on utilise addMovie pour maintenir la cohérence bidirectionnelle
    }

    @Test
    void testProductorToString() {
        // Arrange
        Movie movie1 = new Movie("Matrix", style, 1999, "USA-000001");
        Movie movie2 = new Movie("Inception", style, 2010, "USA-000002");
        productor.addMovie(movie1);
        productor.addMovie(movie2);

        // Act
        String toString = productor.toString();

        // Assert
        assertNotNull(toString);
        assertTrue(toString.contains("Warner Bros"));
        assertTrue(toString.contains("moviesCount=2"));
    }

    @Test
    void testMultipleProductorsWithDifferentMovies() {
        // Arrange
        Productor productor1 = new Productor("Warner Bros");
        Productor productor2 = new Productor("Universal Pictures");

        Movie movie1 = new Movie("Matrix", style, 1999, "USA-000001");
        Movie movie2 = new Movie("Jurassic Park", style, 1993, "USA-000004");

        // Act
        productor1.addMovie(movie1);
        productor2.addMovie(movie2);

        // Assert
        assertEquals(1, productor1.getMovies().size());
        assertEquals(1, productor2.getMovies().size());
        assertEquals(productor1, movie1.getProductor());
        assertEquals(productor2, movie2.getProductor());
    }

    @Test
    void testRemoveMovieFromProductorWithMultipleMovies() {
        // Arrange
        Movie movie1 = new Movie("Matrix", style, 1999, "USA-000001");
        Movie movie2 = new Movie("Inception", style, 2010, "USA-000002");
        Movie movie3 = new Movie("Interstellar", style, 2014, "USA-000003");

        productor.addMovie(movie1);
        productor.addMovie(movie2);
        productor.addMovie(movie3);

        // Act
        productor.removeMovie(movie2);

        // Assert
        assertEquals(2, productor.getMovies().size());
        assertTrue(productor.getMovies().contains(movie1));
        assertFalse(productor.getMovies().contains(movie2));
        assertTrue(productor.getMovies().contains(movie3));
        assertNull(movie2.getProductor());
    }
}
