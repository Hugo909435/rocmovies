package com.ndroc.rocmovies.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Max;
import com.fasterxml.jackson.annotation.JsonBackReference;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "movie")
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "movieid")
    private Integer idMovie;

    @NotBlank(message = "Le titre est obligatoire")
    @Size(max = 100, message = "Le titre ne peut pas dépasser 100 caractères")
    @Column(name = "title", nullable = false, length = 100)
    private String title;

    @NotNull(message = "Le style est obligatoire")
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "styleid", nullable = false)
    private Style style;

    @NotNull(message = "L'année de production est obligatoire")
    @Max(value = 2024, message = "L'année de production ne peut pas être supérieure à 2024")
    @Column(name = "productionyear", nullable = false)
    private Integer productionYear;

    @NotBlank(message = "La référence est obligatoire")
    @Pattern(regexp = "^[A-Z]{2,3}-\\d{6}$", message = "La référence doit être au format pays (2-3 lettres majuscules) suivi d'un tiret et de 6 chiffres (ex: FR-889112, USA-003645, GB-793222)")
    @Column(name = "reference", nullable = false, unique = true, length = 20)
    private String reference;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "producedby")
    @JsonBackReference
    private Productor productor;

    @OneToMany(mappedBy = "movie", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Role> roles = new ArrayList<>();

    public Movie() {
    }

    public Movie(String title, Style style, int productionYear, String reference) {
        this.title = title;
        this.style = style;
        this.productionYear = productionYear;
        this.reference = reference;
    }

    public Integer getIdMovie() {
        return idMovie;
    }

    public void setIdMovie(Integer idMovie) {
        this.idMovie = idMovie;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Style getStyle() {
        return style;
    }

    public void setStyle(Style style) {
        this.style = style;
    }

    public Integer getProductionYear() {
        return productionYear;
    }

    public void setProductionYear(Integer productionYear) {
        this.productionYear = productionYear;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public Productor getProductor() {
        return productor;
    }

    public void setProductor(Productor productor) {
        this.productor = productor;
    }

    public List<Role> getRoles() {
        return roles;
    }

    public void setRoles(List<Role> roles) {
        this.roles = roles;
    }

    public void addRole(Role role) {
        roles.add(role);
        role.setMovie(this);
    }

    public void removeRole(Role role) {
        roles.remove(role);
        role.setMovie(null);
    }

    @Override
    public String toString() {
        return "Movie{" +
                "idMovie=" + idMovie +
                ", title='" + title + '\'' +
                ", style=" + style +
                ", productionYear=" + productionYear +
                ", reference='" + reference + '\'' +
                ", productor=" + productor +
                '}';
    }
}
