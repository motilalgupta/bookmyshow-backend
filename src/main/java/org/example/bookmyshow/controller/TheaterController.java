package org.example.bookmyshow.controller;

import jakarta.validation.Valid;
import org.example.bookmyshow.dto.TheaterDto;
import org.example.bookmyshow.service.TheaterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/theaters")
public class TheaterController {

    @Autowired
    private TheaterService theaterService;

    @PostMapping
    public ResponseEntity<TheaterDto> createTheater(@Valid @RequestBody TheaterDto theaterDto){
        return new ResponseEntity<>(theaterService.createTheater(theaterDto), HttpStatus.CREATED);
    }
    @GetMapping("/{id}")
    public ResponseEntity<TheaterDto> getTheaterById(@PathVariable Long id){
        return ResponseEntity.ok(theaterService.getTheaterById(id));
    }
    @GetMapping
    public ResponseEntity<List<TheaterDto>> getAllTheater(){
        return ResponseEntity.ok(theaterService.getAllTheaters());
    }
    @GetMapping("/city/{city}")
    public ResponseEntity<List<TheaterDto>> getTheaterByCity(@PathVariable String city){
        return ResponseEntity.ok(theaterService.getTheaterByCity(city));
    }
    @PutMapping("/{id}")
    public ResponseEntity<TheaterDto> updateTheater(@PathVariable Long id, @Valid @RequestBody TheaterDto theaterDto){
        return ResponseEntity.ok(theaterService.updateTheater(id,theaterDto));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancelTheater(@PathVariable Long id){
        theaterService.cancelTheater(id);
        return ResponseEntity.noContent().build();
    }

}
