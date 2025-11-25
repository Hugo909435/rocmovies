package com.ndroc.rocmovies.controllers;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.ndroc.rocmovies.entity.Movie;
import com.ndroc.rocmovies.entity.Style;
import com.ndroc.rocmovies.service.IMovieService;
import com.fasterxml.jackson.databind.ObjectMapper;

@WebMvcTest(MovieController.class)
class MovieControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean(name = "movieService1")
    private IMovieService movieService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testGetMovieById_shouldReturnMovieWithStatus200AndJson() throws Exception {
        // Arrange
        Style style = new Style("SF");
        style.setStyleId(1);
        Movie movie = new Movie("Cloud Atlas", style, 2012, "USA-000001");
        movie.setIdMovie(1);
        when(movieService.getMovieById(1L)).thenReturn(Optional.of(movie));

        // Act & Assert
        mockMvc.perform(get("/movie/1"))
            .andExpect(status().isOk())
            .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$.idMovie").value(1))
            .andExpect(jsonPath("$.title").value("Cloud Atlas"))
            .andExpect(jsonPath("$.style.styleName").value("SF"))
            .andExpect(jsonPath("$.productionYear").value(2012))
            .andExpect(jsonPath("$.reference").value("USA-000001"));

        verify(movieService, times(1)).getMovieById(1L);
    }

    @Test
    void testGetMovieById_shouldReturnStatus404WhenMovieNotFound() throws Exception {
        // Arrange
        when(movieService.getMovieById(999L)).thenReturn(Optional.empty());

        // Act & Assert
        mockMvc.perform(get("/movie/999"))
            .andExpect(status().isNotFound())
            .andExpect(content().string("le film numéro 999 n'existe pas"));

        verify(movieService, times(1)).getMovieById(999L);
    }

    @Test
    void testCreateMovie_withValidJson_shouldReturnStatus201() throws Exception {
        // Arrange
        Style style = new Style("ACTION");
        style.setStyleId(3);
        Movie newMovie = new Movie("New Movie", style, 2023, "FR-123456");
        newMovie.setIdMovie(10);
        String movieJson = objectMapper.writeValueAsString(newMovie);

        doNothing().when(movieService).addMovie(any(Movie.class));

        // Act & Assert
        mockMvc.perform(post("/movie")
                .contentType(MediaType.APPLICATION_JSON)
                .content(movieJson))
            .andExpect(status().isCreated())
            .andExpect(content().string("film créé"));

        verify(movieService, times(1)).addMovie(any(Movie.class));
    }

    @Test
    void testCreateMovie_withInvalidJson_shouldReturnStatus400() throws Exception {
        // Arrange - film invalide (titre vide)
        Style style = new Style("ACTION");
        style.setStyleId(3);
        Movie invalidMovie = new Movie("", style, 2023, "FR-123456");
        invalidMovie.setIdMovie(10);
        String movieJson = objectMapper.writeValueAsString(invalidMovie);

        // Act & Assert
        mockMvc.perform(post("/movie")
                .contentType(MediaType.APPLICATION_JSON)
                .content(movieJson))
            .andExpect(status().isBadRequest());

        verify(movieService, never()).addMovie(any(Movie.class));
    }
}
