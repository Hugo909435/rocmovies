package com.ndroc.rocmovies.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "role")
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "roleid")
    private Integer roleId;

    @NotNull(message = "L'acteur est obligatoire")
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "actorid", nullable = false)
    private Actor actor;

    @NotNull(message = "Le film est obligatoire")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "movieid", nullable = false)
    private Movie movie;

    @NotBlank(message = "Le rôle est obligatoire")
    @Size(max = 100, message = "Le rôle ne peut pas dépasser 100 caractères")
    @Column(name = "role", nullable = false, length = 100)
    private String role;

    public Role() {
    }

    public Role(Actor actor, Movie movie, String role) {
        this.actor = actor;
        this.movie = movie;
        this.role = role;
    }

    public Integer getRoleId() {
        return roleId;
    }

    public void setRoleId(Integer roleId) {
        this.roleId = roleId;
    }

    public Actor getActor() {
        return actor;
    }

    public void setActor(Actor actor) {
        this.actor = actor;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return "Role{" +
                "roleId=" + roleId +
                ", actor=" + actor +
                ", role='" + role + '\'' +
                '}';
    }
}
