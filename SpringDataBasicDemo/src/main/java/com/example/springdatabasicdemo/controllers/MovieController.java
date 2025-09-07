package com.example.springdatabasicdemo.controllers;

import com.example.springdatabasicdemo.dtos.MovieDto;
import com.example.springdatabasicdemo.models.Movie;
import com.example.springdatabasicdemo.services.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api")  // Добавлено
public class MovieController {
    @Autowired
    private MovieService movieService;

    @GetMapping("/movies")
    Iterable<MovieDto> allMovies(){
        return movieService.getAllMovies();
    }

    @PostMapping("/movies")
    MovieDto newMovie(@RequestBody MovieDto newMovie){
        return movieService.createMovie(newMovie);
    }

    @DeleteMapping("/movies/{id}")
    void deleteMovie(@PathVariable Integer id) {
        movieService.deleteMovieById(id);
    }

    @GetMapping("/movies/{id}")
    MovieDto oneMovie(@PathVariable Integer id) throws Throwable {
        return (MovieDto) movieService.findMovie(id)
                .orElseThrow(() -> new EntityNotFoundException(id));
    }

    @GetMapping("/director/{directorName}")
    Iterable<MovieDto> byDirector(@PathVariable String directorName) {
        return movieService.findMoviesByDirector(directorName);
    }
}
