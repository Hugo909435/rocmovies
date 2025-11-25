package com.ndroc.rocmovies.service;

import java.util.List;
import java.util.Optional;

import com.ndroc.rocmovies.entity.Borrow;
import com.ndroc.rocmovies.entity.Customer;

public interface ICustomerService {

    Optional<Customer> getCustomerById(Integer id);

    List<Borrow> getBorrowsByCustomerId(Integer customerId);

    Borrow borrowMovie(Integer customerId, Integer movieId);

    Borrow transferBorrow(Integer borrowId, Integer fromCustomerId, Integer toCustomerId);
}
