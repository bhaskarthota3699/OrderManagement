package com.flmfoods.customexceptions;

public class InvalidRatingException extends RuntimeException {
	
	public InvalidRatingException(String message) {
		super(message);
	}

}
