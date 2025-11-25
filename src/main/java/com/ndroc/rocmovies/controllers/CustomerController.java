package com.ndroc.rocmovies.controllers;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ndroc.rocmovies.entity.Borrow;
import com.ndroc.rocmovies.entity.Customer;
import com.ndroc.rocmovies.service.ICustomerService;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    @Autowired
    private ICustomerService customerService;

    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomer(@PathVariable Integer id) {
        return customerService.getCustomerById(id)
                .map(customer -> ResponseEntity.ok(customer))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{id}/borrows")
    public ResponseEntity<List<Borrow>> getCustomerBorrows(@PathVariable Integer id) {
        List<Borrow> borrows = customerService.getBorrowsByCustomerId(id);
        return ResponseEntity.ok(borrows);
    }

    @PostMapping("/{id}/borrow")
    public ResponseEntity<?> borrowMovie(@PathVariable Integer id, @RequestBody Map<String, Integer> request) {
        try {
            Integer movieId = request.get("movieId");
            if (movieId == null) {
                return ResponseEntity.badRequest().body(Map.of("error", "movieId est obligatoire"));
            }

            Borrow borrow = customerService.borrowMovie(id, movieId);
            return ResponseEntity.status(HttpStatus.CREATED).body(borrow);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/{fromId}/transfer/{borrowId}")
    public ResponseEntity<?> transferBorrow(
            @PathVariable Integer fromId,
            @PathVariable Integer borrowId,
            @RequestBody Map<String, Integer> request) {
        try {
            Integer toCustomerId = request.get("toCustomerId");
            if (toCustomerId == null) {
                return ResponseEntity.badRequest().body(Map.of("error", "toCustomerId est obligatoire"));
            }

            Borrow borrow = customerService.transferBorrow(borrowId, fromId, toCustomerId);
            return ResponseEntity.ok(borrow);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", e.getMessage()));
        }
    }
}
