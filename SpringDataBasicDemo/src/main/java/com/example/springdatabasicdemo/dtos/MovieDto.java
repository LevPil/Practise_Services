package com.example.springdatabasicdemo.dtos;
import java.util.Set;
public class MovieDto {
    private int id;
    private String title;
    private int releaseYear;
    private int duration;
    private double rating;
    private DirectorDto director;
    private Set<GenreDto> genres;
    private TrailerDto trailer;
    public MovieDto(int id, String title, int releaseYear, int duration, double rating, DirectorDto director) {
        this.id = id;
        this.title = title;
        this.releaseYear = releaseYear;
        this.duration = duration;
        this.rating = rating;
        this.director = director;
    }

    public MovieDto() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(int releaseYear) {
        this.releaseYear = releaseYear;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public DirectorDto getDirector() {
        return director;
    }

    public void setDirector(DirectorDto director) {
        this.director = director;
    }
    public Set<GenreDto> getGenres() {
        return genres;
    }

    public void setGenres(Set<GenreDto> genres) {
        this.genres = genres;
    }


    public TrailerDto getTrailer() {
        return trailer;
    }

    public void setTrailer(TrailerDto trailer) {
        this.trailer = trailer;
    }

    @Override
    public String toString() {
        return "MovieDto{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", releaseYear=" + releaseYear +
                ", duration=" + duration +
                ", rating=" + rating +
                ", director=" + director +
                ", trailer=" + trailer +
                '}';
    }
}