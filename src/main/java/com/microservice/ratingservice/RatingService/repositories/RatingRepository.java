package com.microservice.ratingservice.RatingService.repositories;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.microservice.ratingservice.RatingService.entities.Rating;
import java.util.List;


public interface RatingRepository extends MongoRepository<Rating, String> {

    List<Rating> findByUserId(String userId);
    List<Rating> findByHotelId(String hotelId);

}
