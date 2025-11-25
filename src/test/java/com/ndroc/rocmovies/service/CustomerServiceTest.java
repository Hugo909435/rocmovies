package com.ndroc.rocmovies.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.ndroc.rocmovies.entity.Borrow;
import com.ndroc.rocmovies.entity.Customer;
import com.ndroc.rocmovies.entity.Movie;
import com.ndroc.rocmovies.entity.Style;
import com.ndroc.rocmovies.repository.BorrowRepository;
import com.ndroc.rocmovies.repository.CustomerRepository;
import com.ndroc.rocmovies.repository.MovieRepository;

@ExtendWith(MockitoExtension.class)
class CustomerServiceTest {

    @Mock
    private CustomerRepository customerRepository;

    @Mock
    private MovieRepository movieRepository;

    @Mock
    private BorrowRepository borrowRepository;

    @InjectMocks
    private CustomerService customerService;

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
    void testGetCustomerById_shouldReturnCustomerWhenExists() {
        // Arrange
        Customer customer = createCustomer(1, "Jean Dupont");
        when(customerRepository.findById(1)).thenReturn(Optional.of(customer));

        // Act
        Optional<Customer> result = customerService.getCustomerById(1);

        // Assert
        assertTrue(result.isPresent());
        assertEquals("Jean Dupont", result.get().getName());
        verify(customerRepository, times(1)).findById(1);
    }

    @Test
    void testGetCustomerById_shouldReturnEmptyWhenNotExists() {
        // Arrange
        when(customerRepository.findById(999)).thenReturn(Optional.empty());

        // Act
        Optional<Customer> result = customerService.getCustomerById(999);

        // Assert
        assertFalse(result.isPresent());
        verify(customerRepository, times(1)).findById(999);
    }

    @Test
    void testGetBorrowsByCustomerId_shouldReturnAllBorrows() {
        // Arrange
        Customer customer = createCustomer(1, "Jean Dupont");
        Movie movie1 = createMovie(1, "Cloud Atlas", "SF", 2012, "USA-000001");
        Movie movie2 = createMovie(2, "Inception", "SF", 2010, "USA-000002");

        List<Borrow> mockBorrows = Arrays.asList(
            createBorrow(1, customer, movie1, "EMPRUNTE"),
            createBorrow(2, customer, movie2, "EMPRUNTE")
        );

        when(borrowRepository.findByCustomerCustomerId(1)).thenReturn(mockBorrows);

        // Act
        List<Borrow> result = customerService.getBorrowsByCustomerId(1);

        // Assert
        assertEquals(2, result.size());
        verify(borrowRepository, times(1)).findByCustomerCustomerId(1);
    }

    @Test
    void testGetBorrowsByCustomerId_shouldReturnEmptyListWhenNoBorrows() {
        // Arrange
        when(borrowRepository.findByCustomerCustomerId(1)).thenReturn(Arrays.asList());

        // Act
        List<Borrow> result = customerService.getBorrowsByCustomerId(1);

        // Assert
        assertEquals(0, result.size());
        verify(borrowRepository, times(1)).findByCustomerCustomerId(1);
    }

    @Test
    void testBorrowMovie_shouldCreateBorrowWhenCustomerAndMovieExist() {
        // Arrange
        Customer customer = createCustomer(1, "Jean Dupont");
        Movie movie = createMovie(1, "Cloud Atlas", "SF", 2012, "USA-000001");
        Borrow expectedBorrow = createBorrow(1, customer, movie, "EMPRUNTE");

        when(customerRepository.findById(1)).thenReturn(Optional.of(customer));
        when(movieRepository.findById(1)).thenReturn(Optional.of(movie));
        when(borrowRepository.save(any(Borrow.class))).thenReturn(expectedBorrow);

        // Act
        Borrow result = customerService.borrowMovie(1, 1);

        // Assert
        assertNotNull(result);
        assertEquals("EMPRUNTE", result.getStatus());
        assertEquals(customer, result.getCustomer());
        assertEquals(movie, result.getMovie());
        verify(customerRepository, times(1)).findById(1);
        verify(movieRepository, times(1)).findById(1);
        verify(borrowRepository, times(1)).save(any(Borrow.class));
    }

    @Test
    void testBorrowMovie_shouldThrowExceptionWhenCustomerNotFound() {
        // Arrange
        when(customerRepository.findById(999)).thenReturn(Optional.empty());

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            customerService.borrowMovie(999, 1);
        });

        assertTrue(exception.getMessage().contains("Client avec l'ID 999 introuvable"));
        verify(customerRepository, times(1)).findById(999);
        verify(movieRepository, never()).findById(any());
        verify(borrowRepository, never()).save(any());
    }

    @Test
    void testBorrowMovie_shouldThrowExceptionWhenMovieNotFound() {
        // Arrange
        Customer customer = createCustomer(1, "Jean Dupont");
        when(customerRepository.findById(1)).thenReturn(Optional.of(customer));
        when(movieRepository.findById(999)).thenReturn(Optional.empty());

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            customerService.borrowMovie(1, 999);
        });

        assertTrue(exception.getMessage().contains("Film avec l'ID 999 introuvable"));
        verify(customerRepository, times(1)).findById(1);
        verify(movieRepository, times(1)).findById(999);
        verify(borrowRepository, never()).save(any());
    }
}
