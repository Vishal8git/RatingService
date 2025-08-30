package com.microservice.ratingservice.RatingService.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.microservice.ratingservice.RatingService.entities.Rating;
import com.microservice.ratingservice.RatingService.services.implementations.RatingService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;




@RestController
@RequestMapping("api/rating")
public class RatingController {

    @Autowired
    private RatingService ratingService;

    @PostMapping()
    public ResponseEntity<Rating> createRating(@RequestBody Rating entity) {
        return new ResponseEntity<>(this.ratingService.createRating(entity), HttpStatus.CREATED);
    }

    @GetMapping()
    public ResponseEntity<List<Rating>> getRating() {
        return new ResponseEntity<>(this.ratingService.getRating(), HttpStatus.OK);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Rating>> getRatingUser(@PathVariable String userId) {
        return new ResponseEntity<>(this.ratingService.getRatingByUserId(userId), HttpStatus.OK);
    }

    @GetMapping("/hotel/{hotelId}")
    public ResponseEntity<List<Rating>> getRatingHotel(@PathVariable String hotelId) {
        return new ResponseEntity<>(this.ratingService.getRatingByhotelId(hotelId), HttpStatus.OK);
    }

    @GetMapping("/{ratingId}")
    public ResponseEntity<Rating> getRatingById(@PathVariable String ratingId) {
        return new ResponseEntity<>(this.ratingService.getRating(ratingId), HttpStatus.OK);
    }

    @PutMapping("/{ratingId}")
    public ResponseEntity<Rating> updateRating(@PathVariable String ratingId, @RequestBody Rating entity) {
        return new ResponseEntity<>(this.ratingService.updateRating(ratingId, entity), HttpStatus.OK);
    }

    @DeleteMapping("/{ratingId}")
    public ResponseEntity<Boolean> deleteRating(@PathVariable String ratingId) {
        this.ratingService.deleteRating(ratingId);
        return new ResponseEntity<>(true, HttpStatus.OK);
    }
    
    
}
