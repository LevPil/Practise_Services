package com.example.springdatabasicdemo.services;
import com.example.springdatabasicdemo.dtos.GenreDto;
import com.example.springdatabasicdemo.models.Genre;
import java.util.List;
import java.util.Optional;
public interface GenreService<ID> {

    GenreDto createGenre(GenreDto genre);

    Optional<GenreDto> findGenre(ID id);

    List<GenreDto> getAllGenres();

    void deleteGenre(Integer id);
}
