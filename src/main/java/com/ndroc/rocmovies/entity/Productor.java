package com.ndroc.rocmovies.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "productor")
public class Productor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "productorid")
    private Integer productorId;

    @NotBlank(message = "Le nom du producteur est obligatoire")
    @Size(max = 100, message = "Le nom du producteur ne peut pas dépasser 100 caractères")
    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @OneToMany(mappedBy = "productor", cascade = CascadeType.ALL, orphanRemoval = false, fetch = FetchType.LAZY)
    @JsonManagedReference
    private List<Movie> movies = new ArrayList<>();

    public Productor() {
    }

    public Productor(String name) {
        this.name = name;
    }

    public Integer getProductorId() {
        return productorId;
    }

    public void setProductorId(Integer productorId) {
        this.productorId = productorId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Movie> getMovies() {
        return movies;
    }

    public void setMovies(List<Movie> movies) {
        this.movies = movies;
    }

    public void addMovie(Movie movie) {
        movies.add(movie);
        movie.setProductor(this);
    }

    public void removeMovie(Movie movie) {
        movies.remove(movie);
        movie.setProductor(null);
    }

    @Override
    public String toString() {
        return "Productor{" +
                "productorId=" + productorId +
                ", name='" + name + '\'' +
                ", moviesCount=" + (movies != null ? movies.size() : 0) +
                '}';
    }
}
