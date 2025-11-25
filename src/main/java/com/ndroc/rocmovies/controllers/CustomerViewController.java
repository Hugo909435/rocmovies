package com.ndroc.rocmovies.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.ndroc.rocmovies.entity.Borrow;
import com.ndroc.rocmovies.entity.Customer;
import com.ndroc.rocmovies.repository.CustomerRepository;
import com.ndroc.rocmovies.repository.MovieRepository;
import com.ndroc.rocmovies.service.ICustomerService;

@Controller
@RequestMapping("/customers")
public class CustomerViewController {

    @Autowired
    private ICustomerService customerService;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private MovieRepository movieRepository;

    @GetMapping
    public String listCustomers(Model model) {
        List<Customer> customers = customerRepository.findAll();
        model.addAttribute("customers", customers);
        return "customers/list";
    }

    @GetMapping("/{id}")
    public String customerDetail(@PathVariable Integer id, Model model, RedirectAttributes redirectAttributes) {
        return customerService.getCustomerById(id)
            .map(customer -> {
                List<Borrow> borrows = customerService.getBorrowsByCustomerId(id);
                model.addAttribute("customer", customer);
                model.addAttribute("borrows", borrows);
                return "customers/detail";
            })
            .orElseGet(() -> {
                redirectAttributes.addFlashAttribute("error", "Le client n°" + id + " n'existe pas");
                return "redirect:/customers";
            });
    }

    @GetMapping("/{id}/borrow")
    public String showBorrowForm(@PathVariable Integer id, Model model, RedirectAttributes redirectAttributes) {
        return customerService.getCustomerById(id)
            .map(customer -> {
                model.addAttribute("customer", customer);
                model.addAttribute("movies", movieRepository.findAll());
                return "customers/borrow";
            })
            .orElseGet(() -> {
                redirectAttributes.addFlashAttribute("error", "Le client n°" + id + " n'existe pas");
                return "redirect:/customers";
            });
    }

    @PostMapping("/{id}/borrow")
    public String borrowMovie(@PathVariable Integer id,
                             @RequestParam Integer movieId,
                             RedirectAttributes redirectAttributes) {
        try {
            customerService.borrowMovie(id, movieId);
            redirectAttributes.addFlashAttribute("success", "Le film a été emprunté avec succès !");
            return "redirect:/customers/" + id;
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/customers/" + id + "/borrow";
        }
    }
}
