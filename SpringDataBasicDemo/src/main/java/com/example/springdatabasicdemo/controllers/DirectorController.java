package com.example.springdatabasicdemo.controllers;
import com.example.springdatabasicdemo.dtos.DirectorDto;
import com.example.springdatabasicdemo.models.Director;
import com.example.springdatabasicdemo.services.MovieService;
import com.example.springdatabasicdemo.services.DirectorService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api")  // Добавлено
public class DirectorController {
    @Autowired
    private DirectorService directorService;

    @GetMapping("/directors")
    Iterable<DirectorDto> allDirectors(){
        return directorService.getAllDirectors();
    }

    @PostMapping("/directors")
    DirectorDto newDirector(@RequestBody DirectorDto newDirector){
        return directorService.createDirector(newDirector);
    }

    @DeleteMapping("/directors/{id}")
    void deleteDirector(@PathVariable Integer id) {
        directorService.deleteDirector(id);
    }

    @GetMapping("/directors/{id}")
    DirectorDto oneDirector(@PathVariable Integer id) throws Throwable {
        return (DirectorDto) directorService.findDirector(id)
                .orElseThrow(() -> new EntityNotFoundException(id));
    }



}