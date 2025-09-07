package com.example.springdatabasicdemo.services;
import com.example.springdatabasicdemo.dtos.DirectorDto;
import com.example.springdatabasicdemo.models.Director;
import java.util.List;
import java.util.Optional;
public interface DirectorService<ID> {
    DirectorDto createDirector(DirectorDto director);

    Optional<DirectorDto> findDirector(ID id);

    List<DirectorDto> getAllDirectors();

    void deleteDirector(Integer id);
}
