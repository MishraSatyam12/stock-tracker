package com.mishra.stock_tracker.exception;

public class FavouriteStockAlreadyExistsException extends RuntimeException{
    public FavouriteStockAlreadyExistsException(String symbol){
        super("Symbol already exixts as favourite: " + symbol);
    }
}
