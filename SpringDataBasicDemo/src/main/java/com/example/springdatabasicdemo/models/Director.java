package com.example.springdatabasicdemo.models;

import jakarta.persistence.*;
import org.hibernate.annotations.Cascade;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "directors")
public class Director extends BaseEntity {

    private String fullName;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "director")
    private Set<Movie> movies;

    public Director(String fullName) {
        this.fullName = fullName;
        this.movies = new HashSet<>();
    }

    protected Director() {

    }

    @Column(name = "full_name", length = 100, nullable = false)
    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Set<Movie> getMovies() {
        return movies;
    }

    public void setMovies(Set<Movie> movies) {
        this.movies = movies;
    }

    @Override
    public String toString() {
        return "Director{" +
                "fullName='" + fullName + '\'' +
                '}';
    }
}