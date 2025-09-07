package com.example.springdatabasicdemo.services;

import com.example.springdatabasicdemo.dtos.MovieDto;
import com.example.springdatabasicdemo.models.Movie;



import java.util.List;
import java.util.Optional;

public interface MovieService<ID> {
    MovieDto createMovie(MovieDto movie);

    void deleteMovieById(Integer id);

    Optional<MovieDto> findMovie(ID id);

    List<MovieDto> getAllMovies();

    List<MovieDto> findMoviesByDirector(String directorName);

}
