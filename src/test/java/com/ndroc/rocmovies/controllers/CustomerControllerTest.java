package com.ndroc.rocmovies.controllers;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.ndroc.rocmovies.entity.Borrow;
import com.ndroc.rocmovies.entity.Customer;
import com.ndroc.rocmovies.entity.Movie;
import com.ndroc.rocmovies.entity.Style;
import com.ndroc.rocmovies.service.ICustomerService;

@WebMvcTest(CustomerController.class)
class CustomerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ICustomerService customerService;

    private Customer createCustomer(int id, String name) {
        Customer customer = new Customer(name);
        customer.setCustomerId(id);
        return customer;
    }

    private Movie createMovie(int id, String title, String styleName, int year, String reference) {
        Style style = new Style(styleName);
        style.setStyleId(id);
        Movie movie = new Movie(title, style, year, reference);
        movie.setIdMovie(id);
        return movie;
    }

    private Borrow createBorrow(int id, Customer customer, Movie movie, String status) {
        Borrow borrow = new Borrow(LocalDate.now(), customer, movie, status);
        borrow.setBorrowId(id);
        return borrow;
    }

    @Test
    void testGetCustomer_shouldReturnCustomerWithStatus200() throws Exception {
        // Arrange
        Customer customer = createCustomer(1, "Jean Dupont");
        when(customerService.getCustomerById(1)).thenReturn(Optional.of(customer));

        // Act & Assert
        mockMvc.perform(get("/customer/1"))
            .andExpect(status().isOk())
            .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$.customerId").value(1))
            .andExpect(jsonPath("$.name").value("Jean Dupont"));

        verify(customerService, times(1)).getCustomerById(1);
    }

    @Test
    void testGetCustomer_shouldReturnStatus404WhenCustomerNotFound() throws Exception {
        // Arrange
        when(customerService.getCustomerById(999)).thenReturn(Optional.empty());

        // Act & Assert
        mockMvc.perform(get("/customer/999"))
            .andExpect(status().isNotFound());

        verify(customerService, times(1)).getCustomerById(999);
    }

    @Test
    void testGetCustomerBorrows_shouldReturnBorrowsWithStatus200() throws Exception {
        // Arrange
        Customer customer = createCustomer(1, "Jean Dupont");
        Movie movie1 = createMovie(1, "Cloud Atlas", "SF", 2012, "USA-000001");
        Movie movie2 = createMovie(2, "Inception", "SF", 2010, "USA-000002");

        List<Borrow> borrows = Arrays.asList(
            createBorrow(1, customer, movie1, "EMPRUNTE"),
            createBorrow(2, customer, movie2, "EMPRUNTE")
        );

        when(customerService.getBorrowsByCustomerId(1)).thenReturn(borrows);

        // Act & Assert
        mockMvc.perform(get("/customer/1/borrows"))
            .andExpect(status().isOk())
            .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$.length()").value(2))
            .andExpect(jsonPath("$[0].borrowId").value(1))
            .andExpect(jsonPath("$[0].status").value("EMPRUNTE"))
            .andExpect(jsonPath("$[0].movie.title").value("Cloud Atlas"))
            .andExpect(jsonPath("$[1].borrowId").value(2))
            .andExpect(jsonPath("$[1].movie.title").value("Inception"));

        verify(customerService, times(1)).getBorrowsByCustomerId(1);
    }

    @Test
    void testGetCustomerBorrows_shouldReturnEmptyListWhenNoBorrows() throws Exception {
        // Arrange
        when(customerService.getBorrowsByCustomerId(1)).thenReturn(Arrays.asList());

        // Act & Assert
        mockMvc.perform(get("/customer/1/borrows"))
            .andExpect(status().isOk())
            .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$.length()").value(0));

        verify(customerService, times(1)).getBorrowsByCustomerId(1);
    }

    @Test
    void testBorrowMovie_shouldReturnStatus201WhenSuccessful() throws Exception {
        // Arrange
        Customer customer = createCustomer(1, "Jean Dupont");
        Movie movie = createMovie(1, "Cloud Atlas", "SF", 2012, "USA-000001");
        Borrow borrow = createBorrow(1, customer, movie, "EMPRUNTE");

        when(customerService.borrowMovie(1, 1)).thenReturn(borrow);

        String requestBody = "{\"movieId\": 1}";

        // Act & Assert
        mockMvc.perform(post("/customer/1/borrow")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestBody))
            .andExpect(status().isCreated())
            .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$.borrowId").value(1))
            .andExpect(jsonPath("$.status").value("EMPRUNTE"))
            .andExpect(jsonPath("$.movie.title").value("Cloud Atlas"));

        verify(customerService, times(1)).borrowMovie(1, 1);
    }

    @Test
    void testBorrowMovie_shouldReturnStatus400WhenMovieIdMissing() throws Exception {
        // Arrange
        String requestBody = "{}";

        // Act & Assert
        mockMvc.perform(post("/customer/1/borrow")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestBody))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.error").value("movieId est obligatoire"));

        verify(customerService, never()).borrowMovie(any(), any());
    }

    @Test
    void testBorrowMovie_shouldReturnStatus404WhenCustomerNotFound() throws Exception {
        // Arrange
        when(customerService.borrowMovie(999, 1))
            .thenThrow(new RuntimeException("Client avec l'ID 999 introuvable"));

        String requestBody = "{\"movieId\": 1}";

        // Act & Assert
        mockMvc.perform(post("/customer/999/borrow")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestBody))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.error").value("Client avec l'ID 999 introuvable"));

        verify(customerService, times(1)).borrowMovie(999, 1);
    }

    @Test
    void testBorrowMovie_shouldReturnStatus404WhenMovieNotFound() throws Exception {
        // Arrange
        when(customerService.borrowMovie(1, 999))
            .thenThrow(new RuntimeException("Film avec l'ID 999 introuvable"));

        String requestBody = "{\"movieId\": 999}";

        // Act & Assert
        mockMvc.perform(post("/customer/1/borrow")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestBody))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.error").value("Film avec l'ID 999 introuvable"));

        verify(customerService, times(1)).borrowMovie(1, 999);
    }
}
