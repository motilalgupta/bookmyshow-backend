package org.example.bookmyshow.controller;

import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.example.bookmyshow.dto.ShowDto;
import org.example.bookmyshow.service.ShowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("api/shows")
public class ShowController {

    @Autowired
    private ShowService showService;

    @PostMapping
    public ResponseEntity<ShowDto> createShow(@Valid @RequestBody  ShowDto showDto){
        return new ResponseEntity<>(showService.createShow(showDto),HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ShowDto> getShowById(@PathVariable Long id){
        return ResponseEntity.ok(showService.getShowById(id));
    }
    @GetMapping
    public ResponseEntity<List<ShowDto>> getAllShows(){
        return ResponseEntity.ok(showService.getAllShows());
    }
    @GetMapping("/movie/{movieId}")
    public ResponseEntity<List<ShowDto>> getShowByMovieId(@PathVariable Long movieId){
        return ResponseEntity.ok(showService.getShowByMovieId(movieId));
    }
    @GetMapping("/screen/{screenId}")
    public ResponseEntity<List<ShowDto>> getShowByScreenId(@PathVariable Long screenId){
        return ResponseEntity.ok(showService.getShowByScreenId(screenId));
    }
    @GetMapping("/{movieId}/{city}")
    public ResponseEntity<List<ShowDto>> getShowByMovieAndCity(@PathVariable Long movieId, @PathVariable String city){
        return ResponseEntity.ok(showService.getShowByMovieAndCity(movieId,city));
    }
    @GetMapping("/{startTime}/{endTime}")
    public ResponseEntity<List<ShowDto>> getShowByDateRange(@PathVariable LocalDateTime startTime, @PathVariable LocalDateTime endTime){
        return ResponseEntity.ok(showService.getShowByDateRange(startTime, endTime));
    }

}
