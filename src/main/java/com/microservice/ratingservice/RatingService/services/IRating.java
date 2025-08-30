package com.microservice.ratingservice.RatingService.services;

import java.util.List;

import com.microservice.ratingservice.RatingService.entities.Rating;

public interface IRating {
    Rating createRating(Rating rating);
    List<Rating> getRating();
    List<Rating> getRatingByUserId(String userId);
    List<Rating> getRatingByhotelId(String hotelId);
    Rating getRating(String ratingId);
    Rating updateRating(String ratingId, Rating rating);
    void deleteRating(String ratingId);
}
