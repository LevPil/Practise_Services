package com.example.springdatabasicdemo.controllers;
import com.example.springdatabasicdemo.dtos.GenreDto;
import com.example.springdatabasicdemo.models.Genre;
import com.example.springdatabasicdemo.services.GenreService;
import com.example.springdatabasicdemo.services.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api")  // Добавлено
public class GenreController {
    @Autowired
    private GenreService genreService;

    @GetMapping("/genres")
    Iterable<GenreDto> allGenres(){
        return genreService.getAllGenres();
    }

    @PostMapping("/genres")
    GenreDto newGenre(@RequestBody GenreDto newGenre){
        return genreService.createGenre(newGenre);
    }

    @DeleteMapping("/genres/{id}")
    void deleteGenre(@PathVariable Integer id) {
        genreService.deleteGenre(id);
    }

    @GetMapping("/genres/{id}")
    GenreDto oneGenre(@PathVariable Integer id) throws Throwable {
        return (GenreDto) genreService.findGenre(id)
                .orElseThrow(() -> new EntityNotFoundException(id));
    }

}