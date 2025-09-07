package com.example.springdatabasicdemo.controllers;
import com.example.springdatabasicdemo.dtos.GenreDto;
import com.example.springdatabasicdemo.dtos.TrailerDto;
import com.example.springdatabasicdemo.models.Trailer;
import com.example.springdatabasicdemo.services.MovieService;
import com.example.springdatabasicdemo.services.TrailerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api")  // Добавлено
public class TrailerController {
    @Autowired
    private TrailerService trailerService;

    @GetMapping("/trailers")
    Iterable<TrailerDto> allTrailers(){
        return trailerService.getAllTrailers();
    }

    @PostMapping("/trailers")
    public TrailerDto newTrailer(@RequestBody TrailerDto newTrailer) {
        return trailerService.createTrailer(newTrailer);
    }

    @DeleteMapping("/trailers/{id}")
    public void deleteTrailer(@PathVariable Integer id) {
        trailerService.deleteTrailer(id);
    }
    @GetMapping("/trailers/{id}")
    TrailerDto oneTrailer(@PathVariable Integer id) throws Throwable {
        return (TrailerDto) trailerService.findTrailer(id)
                .orElseThrow(() -> new EntityNotFoundException(id));
    }

}
