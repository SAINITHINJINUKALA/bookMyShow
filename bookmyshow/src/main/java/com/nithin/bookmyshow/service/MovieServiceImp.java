package com.nithin.bookmyshow.service;


import com.nithin.bookmyshow.entity.Movie;
import com.nithin.bookmyshow.repository.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;

public class MovieServiceImp implements MovieService {

    @Autowired
    private MovieRepository movieRepository;

    @Override
    public Movie addMovie(Movie movie) {
        return movieRepository.save(movie);
    }

    @Override
    public Movie getMovieId(Long id) {
        return movieRepository.findById(id).orElseThrow();
    }

    @Override
    public Movie getAllMovies() {
        return null;
    }


    @Override
    public Movie deleteMovie(Long id) {
        return null;
    }

    @Override
    public Movie updateMovie(Long id, Movie movie) {
        return null;
    }
}
