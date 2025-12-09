package com.leonel_mendoza.movies_api.service;

import com.leonel_mendoza.movies_api.Model.Movie;
import com.leonel_mendoza.movies_api.repository.MovieRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {

    private final MovieRepository repository;

    public MovieService(MovieRepository repository) {
        this.repository = repository;
    }

    public List<Movie> getAll() {
        return repository.findAll();
    }

    public Movie getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Movie save(Movie movie) {
        return repository.save(movie);
    }

    public Movie update(Long id, Movie movieData) {
        Movie movie = getById(id);
        if (movie == null) return null;

        movie.setTitle(movieData.getTitle());
        movie.setYear(movieData.getYear());

        return repository.save(movie);
    }

    public boolean delete(Long id) {
        if (!repository.existsById(id)) return false;
        repository.deleteById(id);
        return true;
    }

    public List<Movie> searchByTitle(String title) {
        return repository.findByTitleContainingIgnoreCase(title);
    }
}
