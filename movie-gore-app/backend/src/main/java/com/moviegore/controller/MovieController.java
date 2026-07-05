package com.moviegore.controller;

import com.moviegore.model.Movie;
import com.moviegore.service.MovieService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movies")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping
    public List<Movie> searchMovies(
            @RequestParam(required = false) String query,
            @RequestParam(required = false) Double minGore,
            @RequestParam(required = false) Double maxGore,
            @RequestParam(required = false) String genre,
            @RequestParam(required = false, defaultValue = "goreRating") String sortBy,
            @RequestParam(required = false, defaultValue = "asc") String sortDir
    ) {
        return movieService.searchMovies(query, minGore, maxGore, genre, sortBy, sortDir);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Movie> getMovie(@PathVariable Long id) {
        return movieService.getById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Movie addMovie(@Valid @RequestBody Movie movie) {
        return movieService.addMovie(movie);
    }
}
