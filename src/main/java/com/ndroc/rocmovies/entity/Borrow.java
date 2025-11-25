package com.ndroc.rocmovies.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

@Entity
@Table(name = "borrow")
public class Borrow {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "borrowid")
    private Integer borrowId;

    @NotNull(message = "La date d'emprunt est obligatoire")
    @Column(name = "date", nullable = false)
    private LocalDate date;

    @NotNull(message = "Le client est obligatoire")
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "customerid", nullable = false)
    private Customer customer;

    @NotNull(message = "Le film est obligatoire")
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "movieid", nullable = false)
    private Movie movie;

    @NotBlank(message = "Le statut est obligatoire")
    @Size(max = 20, message = "Le statut ne peut pas dépasser 20 caractères")
    @Column(name = "status", nullable = false, length = 20)
    private String status;

    public Borrow() {
    }

    public Borrow(LocalDate date, Customer customer, Movie movie, String status) {
        this.date = date;
        this.customer = customer;
        this.movie = movie;
        this.status = status;
    }

    public Integer getBorrowId() {
        return borrowId;
    }

    public void setBorrowId(Integer borrowId) {
        this.borrowId = borrowId;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Borrow{" +
                "borrowId=" + borrowId +
                ", date=" + date +
                ", customer=" + customer +
                ", movie=" + movie +
                ", status='" + status + '\'' +
                '}';
    }
}
