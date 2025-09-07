package com.example.springdatabasicdemo.models;

import jakarta.persistence.*;
import org.hibernate.annotations.Cascade;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "genres")
public class Genre extends BaseEntity {

    private String name;

    @ManyToMany(fetch = FetchType.LAZY, mappedBy = "genres")
    @Cascade(org.hibernate.annotations.CascadeType.ALL)
    private Set<Movie> movies;

    public Genre(String name) {
        this.name = name;
        this.movies = new HashSet<>();
    }

    protected Genre() {
    }

    @Column(name = "name", length = 50, nullable = false)
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<Movie> getMovies() {
        return movies;
    }

    public void setMovies(Set<Movie> movies) {
        this.movies = movies;
    }

    @Override
    public String toString() {
        return "Genre{" +
                "name='" + name + '\'' +
                '}';
    }
}
