package com.example.springdatabasicdemo.services.impl;

import com.example.springdatabasicdemo.dtos.DirectorDto;
import com.example.springdatabasicdemo.models.Director;
import com.example.springdatabasicdemo.repositories.DirectorRepository;
import com.example.springdatabasicdemo.services.DirectorService;
import jakarta.persistence.EntityNotFoundException;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.ArrayList;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class DirectorServiceImpl implements DirectorService<Integer> {
    @Autowired
    private DirectorRepository directorRepository;
    @Autowired
    private ModelMapper modelMapper;
    @Override
    public DirectorDto createDirector(DirectorDto directorDto) {
        Director director = modelMapper.map(directorDto, Director.class);
        Director savedDirector = directorRepository.save(director);
        return modelMapper.map(savedDirector, DirectorDto.class);
    }
    @Override
    public Optional<DirectorDto> findDirector(Integer id) {
        Director director = directorRepository.findById(id).orElse(null);
        if (director != null) {
            DirectorDto directorDto = modelMapper.map(director, DirectorDto.class);
            return Optional.of(directorDto);
        } else {
            return Optional.empty();
        }
    }
    @Override
    public List<DirectorDto> getAllDirectors() {
        List<Director> directors = directorRepository.findAll();
        List<DirectorDto> directorDtos = new ArrayList<>();
        for (Director director : directors) {
            DirectorDto directorDto = modelMapper.map(director, DirectorDto.class);
            directorDtos.add(directorDto);
        }
        return directorDtos;
    }
    @Override
    public void deleteDirector(Integer id) {
        Director director = directorRepository.findById(id).orElse(null);
        if (director == null) {
            throw new EntityNotFoundException("Режиссер с ID " + id + " не найден!");
        }
        if (!director.getMovies().isEmpty()) {
            throw new IllegalArgumentException("Нельзя удалить режиссера, у которого есть фильмы!");
        }
        directorRepository.delete(director);
    }
}