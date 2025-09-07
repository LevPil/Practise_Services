package com.example.springdatabasicdemo.models;

import jakarta.persistence.*;
import org.hibernate.annotations.Cascade;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "trailers")
public class Trailer extends BaseEntity {

    private String url;

    @OneToOne(mappedBy = "trailer")
    private Movie movie;

    public Trailer() {
    }

    public Trailer(String url) {
        this.url = url;
    }

    @Column(name = "url", length = 255, nullable = false)
    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    @Override
    public String toString() {
        return "Trailer{" +
                "url='" + url + '\'' +
                '}';
    }
}
