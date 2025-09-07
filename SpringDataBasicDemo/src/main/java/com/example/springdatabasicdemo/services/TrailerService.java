package com.example.springdatabasicdemo.services;

import com.example.springdatabasicdemo.dtos.TrailerDto;
import com.example.springdatabasicdemo.dtos.MovieDto;

import java.util.List;
import java.util.Optional;

public interface TrailerService<ID> {
    TrailerDto createTrailer(TrailerDto trailer);
    Optional<TrailerDto> findTrailer(Integer id);
    List<TrailerDto> getAllTrailers();
    void deleteTrailer(Integer id);
    MovieDto addTrailerToMovie(Integer movieId, TrailerDto trailerDto);
}