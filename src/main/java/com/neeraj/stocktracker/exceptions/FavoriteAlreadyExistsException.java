package com.neeraj.stocktracker.exceptions;

public class FavoriteAlreadyExistsException extends RuntimeException {
    public FavoriteAlreadyExistsException(String symbol) {
        super("Stock " + symbol + " already exists in favorites");
    }
}
