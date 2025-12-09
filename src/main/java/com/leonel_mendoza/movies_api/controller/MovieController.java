package com.leonel_mendoza.movies_api.controller;

import com.leonel_mendoza.movies_api.Model.Movie;
import com.leonel_mendoza.movies_api.service.MovieService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movies")
@CrossOrigin(origins = "*")
public class MovieController {

    private final MovieService service;

    public MovieController(MovieService service) {
        this.service = service;
    }

    @GetMapping
    public List<Movie> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Movie getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public Movie create(@RequestBody Movie movie) {
        return service.save(movie);
    }

    @PutMapping("/{id}")
    public Movie update(@PathVariable Long id, @RequestBody Movie movie) {
        return service.update(id, movie);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        return service.delete(id) ? "Deleted" : "Not found";
    }

    @GetMapping("/search")
    public List<Movie> search(@RequestParam String title) {
        return service.searchByTitle(title);
    }
}
