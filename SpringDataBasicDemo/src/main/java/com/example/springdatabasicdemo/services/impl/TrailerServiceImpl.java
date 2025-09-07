package com.example.springdatabasicdemo.services.impl;

import com.example.springdatabasicdemo.dtos.TrailerDto;
import com.example.springdatabasicdemo.dtos.MovieDto;
import com.example.springdatabasicdemo.models.Trailer;
import com.example.springdatabasicdemo.models.Movie;
import com.example.springdatabasicdemo.repositories.TrailerRepository;
import com.example.springdatabasicdemo.repositories.MovieRepository;
import com.example.springdatabasicdemo.services.TrailerService;
import jakarta.persistence.EntityNotFoundException;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.ArrayList;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TrailerServiceImpl implements TrailerService {

    @Autowired
    private TrailerRepository trailerRepository;

    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public TrailerDto createTrailer(TrailerDto trailerDto) {
        Trailer trailer = modelMapper.map(trailerDto, Trailer.class);
        Trailer savedTrailer = trailerRepository.save(trailer);
        return modelMapper.map(savedTrailer, TrailerDto.class);
    }

    @Override
    public Optional<TrailerDto> findTrailer(Integer id) {
        Trailer trailer = trailerRepository.findById(id).orElse(null);
        if (trailer != null) {
            TrailerDto trailerDto = modelMapper.map(trailer, TrailerDto.class);
            return Optional.of(trailerDto);
        } else {
            return Optional.empty();
        }
    }

    @Override
    public List<TrailerDto> getAllTrailers() {
        List<Trailer> trailers = trailerRepository.findAll();
        List<TrailerDto> trailerDtos = new ArrayList<>();

        for (Trailer trailer : trailers) {
            TrailerDto trailerDto = modelMapper.map(trailer, TrailerDto.class);
            trailerDtos.add(trailerDto);
        }

        return trailerDtos;
    }

    @Override
    public void deleteTrailer(Integer id) {
        Trailer trailer = trailerRepository.findById(id).orElse(null);
        if (trailer == null) {
            throw new EntityNotFoundException("Трейлер с ID " + id + " не найден!");
        }

        if (trailer.getMovie() != null) {
            throw new IllegalStateException("Данный трейлер привязан к фильму!");
        }

        trailerRepository.delete(trailer);
    }
    @Override
    public MovieDto addTrailerToMovie(Integer movieId, TrailerDto trailerDto) {
        Movie movie = movieRepository.findById(movieId).orElse(null);
        if (movie == null) {
            throw new EntityNotFoundException("Фильм с ID " + movieId + " не найден!");
        }

        Trailer trailer = modelMapper.map(trailerDto, Trailer.class);
        trailer = trailerRepository.save(trailer);

        movie.setTrailer(trailer);
        Movie updatedMovie = movieRepository.save(movie);

        return modelMapper.map(updatedMovie, MovieDto.class);
    }
}