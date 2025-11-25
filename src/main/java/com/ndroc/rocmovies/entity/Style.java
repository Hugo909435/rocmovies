package com.ndroc.rocmovies.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "style")
public class Style {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "styleid")
    private Integer styleId;

    @NotBlank(message = "Le nom du style est obligatoire")
    @Size(max = 50, message = "Le nom du style ne peut pas dépasser 50 caractères")
    @Column(name = "stylename", nullable = false, length = 50)
    private String styleName;

    public Style() {
    }

    public Style(String styleName) {
        this.styleName = styleName;
    }

    public Integer getStyleId() {
        return styleId;
    }

    public void setStyleId(Integer styleId) {
        this.styleId = styleId;
    }

    public String getStyleName() {
        return styleName;
    }

    public void setStyleName(String styleName) {
        this.styleName = styleName;
    }

    @Override
    public String toString() {
        return "Style{" +
                "styleId=" + styleId +
                ", styleName='" + styleName + '\'' +
                '}';
    }
}
