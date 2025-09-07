package com.example.springdatabasicdemo.services.impl;


import com.example.springdatabasicdemo.dtos.MovieDto;
import com.example.springdatabasicdemo.repositories.MovieRepository;
import com.example.springdatabasicdemo.models.Movie;


import jakarta.persistence.EntityNotFoundException;
import com.example.springdatabasicdemo.services.MovieService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.ArrayList;
@Service
public class MovieServiceImpl implements MovieService<Integer> {

    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private ModelMapper modelMapper;


    @Override
    public MovieDto createMovie(MovieDto movieDto) {
        Movie movie = modelMapper.map(movieDto, Movie.class);
        Movie savedMovie = movieRepository.save(movie);
        return modelMapper.map(savedMovie, MovieDto.class);
    }

    @Override
    public void deleteMovieById(Integer id) {
        Movie movie = movieRepository.findById(id).orElse(null);
        if (movie == null) {
            throw new EntityNotFoundException("Фильм с ID " + id + " не найден!");
        }
        movieRepository.delete(movie);
    }


    @Override
    public Optional<MovieDto> findMovie(Integer id) {
        Movie movie = movieRepository.findById(id).orElse(null);
        if (movie != null) {
            MovieDto movieDto = modelMapper.map(movie, MovieDto.class);
            return Optional.of(movieDto);
        } else {
            return Optional.empty();
        }
    }

    @Override
    public List<MovieDto> getAllMovies() {
        List<Movie> movies = movieRepository.findAll();
        List<MovieDto> movieDtos = new ArrayList<>();

        for (Movie movie : movies) {
            MovieDto movieDto = modelMapper.map(movie, MovieDto.class);
            movieDtos.add(movieDto);
        }

        return movieDtos;
    }
    @Override
    public List<MovieDto> findMoviesByDirector(String directorName) {
        return movieRepository.findAll().stream()
                .filter(movie -> movie.getDirector() != null &&
                        movie.getDirector().getFullName().toLowerCase().contains(directorName.toLowerCase()))
                .map(movie -> modelMapper.map(movie, MovieDto.class))
                .collect(Collectors.toList());
    }

}
