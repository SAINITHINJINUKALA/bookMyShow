package com.nithin.bookmyshow.service;


import com.nithin.bookmyshow.entity.Movie;
import org.springframework.stereotype.Service;

@Service
public interface MovieService {

    Movie addMovie(Movie movie);
    Movie getMovieId(Long id);
    Movie getAllMovies();
    Movie deleteMovie(Long id);
    Movie updateMovie(Long id,Movie movie);

}
