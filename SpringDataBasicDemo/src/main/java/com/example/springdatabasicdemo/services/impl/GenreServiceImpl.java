package com.example.springdatabasicdemo.services.impl;

import com.example.springdatabasicdemo.dtos.GenreDto;
import com.example.springdatabasicdemo.models.Genre;
import com.example.springdatabasicdemo.repositories.GenreRepository;
import com.example.springdatabasicdemo.services.GenreService;
import jakarta.persistence.EntityNotFoundException;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.ArrayList;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class GenreServiceImpl implements GenreService<Integer> {
    @Autowired
    private GenreRepository genreRepository;
    @Autowired
    private ModelMapper modelMapper;
    @Override
    public GenreDto createGenre(GenreDto genreDto) {
        Genre genre = modelMapper.map(genreDto, Genre.class);
        Genre savedGenre = genreRepository.save(genre);
        return modelMapper.map(savedGenre, GenreDto.class);
    }
    @Override
    public Optional<GenreDto> findGenre(Integer id) {
        Genre genre = genreRepository.findById(id).orElse(null);
        if (genre != null) {
            GenreDto genreDto = modelMapper.map(genre, GenreDto.class);
            return Optional.of(genreDto);
        } else {
            return Optional.empty();
        }
    }
    @Override
    public List<GenreDto> getAllGenres() {
        List<Genre> genres = genreRepository.findAll();
        List<GenreDto> genreDtos = new ArrayList<>();
        for (Genre genre : genres) {
            GenreDto genreDto = modelMapper.map(genre, GenreDto.class);
            genreDtos.add(genreDto);
        }
        return genreDtos;
    }
    @Override
    public void deleteGenre(Integer id) {
        Genre genre = genreRepository.findById(id).orElse(null);
        if (genre == null) {
            throw new EntityNotFoundException("Жанр с ID " + id + " не найден!");
        }
        if (!genre.getMovies().isEmpty()) {
            throw new IllegalArgumentException("Нельзя удалить жанр, который используется в фильмах!");
        }
        genreRepository.delete(genre);
    }
}