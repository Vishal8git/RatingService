package com.microservice.ratingservice.RatingService.services.implementations;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.microservice.ratingservice.RatingService.entities.Rating;
import com.microservice.ratingservice.RatingService.exceptions.ResourceNotFound;
import com.microservice.ratingservice.RatingService.repositories.RatingRepository;
import com.microservice.ratingservice.RatingService.services.IRating;

@Service
public class RatingService implements IRating {

    @Autowired
    private RatingRepository ratingRepository;

    @Override
    public Rating createRating(Rating rating) {
        return this.ratingRepository.save(rating);
    }

    @Override
    public List<Rating> getRating() {
        return this.ratingRepository.findAll();
    }

    @Override
    public List<Rating> getRatingByUserId(String userId) {
        return this.ratingRepository.findByUserId(userId);
    }

    @Override
    public List<Rating> getRatingByhotelId(String hotelId) {
        return this.ratingRepository.findByHotelId(hotelId);
    }

    @Override
    public Rating getRating(String ratingId) {
        var rating = this.ratingRepository.findById(ratingId)
        .orElseThrow(() -> new ResourceNotFound("Rating", "ratingId", ratingId));
        return rating;
    }

    @Override
    public Rating updateRating(String ratingId, Rating rating) {
        var entity = this.ratingRepository.findById(ratingId)
        .orElseThrow(() -> new ResourceNotFound("Rating", "ratingId", ratingId));
        entity.setHotelId(rating.getHotelId());
        entity.setUserId(rating.getUserId());
        entity.setFeedback(rating.getFeedback());
        entity.setRating(rating.getRating());

        var updatedENtity = this.ratingRepository.save(entity);
        return updatedENtity;
    }

    @Override
    public void deleteRating(String ratingId) {
         var entity = this.ratingRepository.findById(ratingId)
        .orElseThrow(() -> new ResourceNotFound("Rating", "ratingId", ratingId));
        this.ratingRepository.delete(entity);
    }

}
