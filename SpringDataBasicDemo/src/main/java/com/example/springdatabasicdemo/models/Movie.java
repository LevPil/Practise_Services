package com.example.springdatabasicdemo.models;

import jakarta.persistence.*;
import org.hibernate.annotations.Cascade;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "movies")
public class Movie extends BaseEntity {

    private String title;
    private Integer releaseYear;
    private Integer duration;
    private double rating;

    @ManyToOne(optional = false)
    @JoinColumn(name = "director_id", nullable = false)
    private Director director;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "movie_genre")
    private Set<Genre> genres;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY, orphanRemoval = true)
    @JoinColumn(name = "trailer_id", referencedColumnName = "id")
    private Trailer trailer;

    public Movie(String title, Integer releaseYear, Integer duration, double rating) {
        this.title = title;
        this.releaseYear = releaseYear;
        this.duration = duration;
        this.rating = rating;
    }

    protected Movie() {
    }

    @Column(name = "title", length = 200, nullable = false)
    public String getTitle() {
        return title;
    }

    private void setTitle(String title) {
        this.title = title;
    }

    @Column(name = "release_year", nullable = false)
    public Integer getReleaseYear() {
        return releaseYear;
    }

    private void setReleaseYear(Integer releaseYear) {
        this.releaseYear = releaseYear;
    }

    @Column(name = "duration")
    public Integer getDuration() {
        return duration;
    }

    private void setDuration(Integer duration) {
        this.duration = duration;
    }

    public Director getDirector() {
        return director;
    }

    public void setDirector(Director director) {
        this.director = director;
    }

    @Column(name = "rating", nullable = false)
    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public Trailer getTrailer() {
        return trailer;
    }

    public void setTrailer(Trailer trailer) {
        this.trailer = trailer;
    }

    @Override
    public String toString() {
        return "Movie{" +
                "title='" + title + '\'' +
                ", releaseYear=" + releaseYear +
                ", duration=" + duration +
                ", rating=" + rating +
                ", director=" + director +
                ", trailer=" + trailer +
                '}';
    }
}