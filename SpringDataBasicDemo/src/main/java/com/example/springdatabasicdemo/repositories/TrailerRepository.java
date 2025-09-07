package com.example.springdatabasicdemo.repositories;

import com.example.springdatabasicdemo.models.Trailer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface TrailerRepository extends JpaRepository<Trailer,Integer> {
    List<Trailer> findByUrl(String urlPart);
        List<Trailer> findByMovieIsNullOrderByIdDesc();
}
