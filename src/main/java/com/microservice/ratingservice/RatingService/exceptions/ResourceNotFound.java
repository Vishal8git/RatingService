package com.microservice.ratingservice.RatingService.exceptions;

public class ResourceNotFound extends RuntimeException {
    public ResourceNotFound(String ResourceName, String ResourceIdentifierName, String ResourceIdenfier) {
        super(String.format("%s not found for %s : %s",ResourceName, ResourceIdentifierName, ResourceIdenfier));
    }
}
