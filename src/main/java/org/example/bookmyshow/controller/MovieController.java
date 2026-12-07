package org.example.bookmyshow.controller;

import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.example.bookmyshow.dto.MovieDto;
import org.example.bookmyshow.model.Movie;
import org.example.bookmyshow.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movies")
public class MovieController {

    @Autowired
    private MovieService movieService;

    @PostMapping
    public ResponseEntity<MovieDto> createMovie(@Valid @RequestBody MovieDto movieDto){
        return new ResponseEntity<>(movieService.createMovie(movieDto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MovieDto> getMovieById(@PathVariable Long id){
        return ResponseEntity.ok(movieService.getMovieById(id));
    }

    @GetMapping
    public ResponseEntity<List<MovieDto>> getAllMovies(){
        return ResponseEntity.ok(movieService.getAllMovies());
    }

    @GetMapping("/language/{language}")
    public ResponseEntity<List<MovieDto>> getMovieByLanguage(@PathVariable String language){
        return ResponseEntity.ok(movieService.getMovieByLanguage(language));
    }

    @GetMapping("/title/{title}")
    public ResponseEntity<List<MovieDto>> getMovieByTitle(@PathVariable String title){
         return ResponseEntity.ok(movieService.getMovieByTitle(title));
    }

    @GetMapping("/genre/{genre}")
    public ResponseEntity<List<MovieDto>> getMovieByGenre(@PathVariable String genre){
        return ResponseEntity.ok(movieService.getMovieByGenre(genre));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MovieDto> updateMovie(@PathVariable Long id, @RequestBody MovieDto movieDto){
        return ResponseEntity.ok(movieService.updateMovie(id,movieDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMovie(@PathVariable Long id){
        movieService.deleteMovie(id);
        return ResponseEntity.noContent().build();
    }
    
}
