package com.ndroc.rocmovies.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ndroc.rocmovies.entity.Borrow;
import com.ndroc.rocmovies.entity.Customer;
import com.ndroc.rocmovies.entity.Movie;
import com.ndroc.rocmovies.repository.BorrowRepository;
import com.ndroc.rocmovies.repository.CustomerRepository;
import com.ndroc.rocmovies.repository.MovieRepository;

@Service
public class CustomerService implements ICustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private BorrowRepository borrowRepository;

    @Override
    public Optional<Customer> getCustomerById(Integer id) {
        return customerRepository.findById(id);
    }

    @Override
    public List<Borrow> getBorrowsByCustomerId(Integer customerId) {
        return borrowRepository.findByCustomerCustomerId(customerId);
    }

    @Override
    public Borrow borrowMovie(Integer customerId, Integer movieId) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Client avec l'ID " + customerId + " introuvable"));

        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new RuntimeException("Film avec l'ID " + movieId + " introuvable"));

        Borrow borrow = new Borrow(LocalDate.now(), customer, movie, "EMPRUNTE");
        return borrowRepository.save(borrow);
    }

    @Override
    public Borrow transferBorrow(Integer borrowId, Integer fromCustomerId, Integer toCustomerId) {
        Borrow borrow = borrowRepository.findById(borrowId)
                .orElseThrow(() -> new RuntimeException("Emprunt avec l'ID " + borrowId + " introuvable"));

        if (!borrow.getCustomer().getCustomerId().equals(fromCustomerId)) {
            throw new RuntimeException("Cet emprunt n'appartient pas au client " + fromCustomerId);
        }

        Customer toCustomer = customerRepository.findById(toCustomerId)
                .orElseThrow(() -> new RuntimeException("Client destinataire avec l'ID " + toCustomerId + " introuvable"));

        borrow.setCustomer(toCustomer);
        return borrowRepository.save(borrow);
    }
}
