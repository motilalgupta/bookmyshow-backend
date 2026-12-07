package org.example.bookmyshow.controller;

import jakarta.validation.Valid;
import org.example.bookmyshow.dto.BookingDto;
import org.example.bookmyshow.dto.BookingRequestDto;
import org.example.bookmyshow.model.Booking;
import org.example.bookmyshow.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.service.annotation.PostExchange;

import java.util.List;

@RestController
@RequestMapping("/api")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping
    public ResponseEntity<BookingDto> createBooking(@Valid @RequestBody BookingRequestDto bookingRequest){
        return new ResponseEntity<>(bookingService.createBooking(bookingRequest), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookingDto> getBookingById(@PathVariable Long id){
        return ResponseEntity.ok(bookingService.getBookingById(id));
    }

    @GetMapping("/number/{number}")
    public ResponseEntity<BookingDto> getBookingByNumber(@PathVariable String number){
        return ResponseEntity.ok(bookingService.getBookingByNumber(number));
    }

    @GetMapping("/userId/{userId}")
    public ResponseEntity<List<BookingDto>> getBookingByUserId(@PathVariable Long userId){
        return ResponseEntity.ok(bookingService.getBookingByUserId(userId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<BookingDto> cancelTicket(@PathVariable Long id){
        bookingService.cancelTicket(id);
        return ResponseEntity.noContent().build();
    }
        
}
