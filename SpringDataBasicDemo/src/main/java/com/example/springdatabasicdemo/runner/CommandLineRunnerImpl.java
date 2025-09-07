package com.example.springdatabasicdemo.runner;

import com.example.springdatabasicdemo.dtos.MovieDto;
import com.example.springdatabasicdemo.dtos.DirectorDto;
import com.example.springdatabasicdemo.dtos.GenreDto;
import com.example.springdatabasicdemo.dtos.TrailerDto;
import com.example.springdatabasicdemo.services.DirectorService;
import com.example.springdatabasicdemo.services.GenreService;
import com.example.springdatabasicdemo.services.MovieService;
import com.example.springdatabasicdemo.services.TrailerService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.Set;
import java.util.HashSet;

@Component
public class CommandLineRunnerImpl implements CommandLineRunner {

    @Autowired
    private MovieService movieService;

    @Autowired
    private DirectorService directorService;
    @Autowired
    private GenreService genreService;
    @Autowired
    private TrailerService trailerService;

    @Transactional
    @Override
    public void run(String... args) throws Exception {
        seedData();
        testData();
    }

    private void printAllMoviesByDirector(String directorName) {
        System.out.println("Фильмы режиссера " + directorName + ":");
        movieService.findMoviesByDirector(directorName).forEach(System.out::println);
    }

    private void seedData() {
        System.out.println("Заполнение БД: ");


        DirectorDto d1 = new DirectorDto();
        d1.setFullName("Quentin Tarantino");

        DirectorDto d2 = new DirectorDto();
        d2.setFullName("Christopher Nolan");

        DirectorDto d3 = new DirectorDto();
        d3.setFullName("Guy Richie");

        DirectorDto d4 = new DirectorDto();
        d4.setFullName("Itan Cohen");


        d1 = directorService.createDirector(d1);
        d2 = directorService.createDirector(d2);
        d3 = directorService.createDirector(d3);
        d4 = directorService.createDirector(d4);


        GenreDto ge1 = new GenreDto();
        ge1.setName("Criminal");

        GenreDto ge2 = new GenreDto();
        ge2.setName("Action");

        GenreDto ge3 = new GenreDto();
        ge3.setName("Detective");

        GenreDto ge4 = new GenreDto();
        ge4.setName("Comedy");


        ge1 = genreService.createGenre(ge1);
        ge2 = genreService.createGenre(ge2);
        ge3 = genreService.createGenre(ge3);
        ge4 = genreService.createGenre(ge4);


        MovieDto m1 = new MovieDto();
        m1.setTitle("Reservoir Dogs");
        m1.setReleaseYear(1993);
        m1.setDuration(100);
        m1.setRating(8.1);
        m1.setDirector(d1);

        MovieDto m2 = new MovieDto();
        m2.setTitle("Dark Knight");
        m2.setReleaseYear(2008);
        m2.setDuration(152);
        m2.setRating(8.5);
        m2.setDirector(d2);

        MovieDto m3 = new MovieDto();
        m3.setTitle("Sherlock Holmes");
        m3.setReleaseYear(2009);
        m3.setDuration(128);
        m3.setRating(8.2);
        m3.setDirector(d3);

        MovieDto m4 = new MovieDto();
        m4.setTitle("Big Lebowski");
        m4.setReleaseYear(1998);
        m4.setDuration(117);
        m4.setRating(7.8);
        m4.setDirector(d4);


        m1 = movieService.createMovie(m1);
        m2 = movieService.createMovie(m2);
        m3 = movieService.createMovie(m3);
        m4 = movieService.createMovie(m4);


        TrailerDto t1 = new TrailerDto();
        t1.setUrl("https://www.youtube.com/res");
        t1 = trailerService.createTrailer(t1);

        TrailerDto t2 = new TrailerDto();
        t2.setUrl("https://www.youtube.com/dk");
        t2 = trailerService.createTrailer(t2);


        m1 = trailerService.addTrailerToMovie(m1.getId(), t1);
        m2 = trailerService.addTrailerToMovie(m2.getId(), t2);

        System.out.println("Данные успешно добавлены");

        Set<GenreDto> genres1 = new HashSet<>();
        genres1.add(ge1);
        genres1.add(ge2);
        m1.setGenres(genres1);
        m1 = movieService.createMovie(m1);
        System.out.println("Фильм 1 создан с жанрами");
    }

    private void testData() {
       printAllMoviesByDirector("Quentin Tarantino");

        System.out.println("\nВсе жанры:");
        genreService.getAllGenres().forEach(System.out::println);

        System.out.println("\nРежиссёр с ID 3:");
        directorService.findDirector(3).ifPresent(System.out::println);

        System.out.println("\nВсе трейлеры:");
        trailerService.getAllTrailers().forEach(System.out::println);

           System.out.println("\nТрейлер с ID 1:");
        trailerService.findTrailer(1).ifPresent(System.out::println);
    }
}