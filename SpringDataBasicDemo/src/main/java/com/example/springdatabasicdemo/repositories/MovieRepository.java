package com.example.springdatabasicdemo.repositories;

import com.example.springdatabasicdemo.models.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MovieRepository extends JpaRepository<Movie,Integer>{
    List<Movie> findByReleaseYear(Integer releaseYear);
    List<Movie> findByTitleAndRating(String title, double rating);
    List<Movie> findByRatingGreaterThan(Double rating);
}
