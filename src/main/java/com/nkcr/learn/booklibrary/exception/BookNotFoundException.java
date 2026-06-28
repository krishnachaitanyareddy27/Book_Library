package com.nkcr.learn.booklibrary.exception;


public class BookNotFoundException extends RuntimeException {
    public BookNotFoundException(int id){
        super("The book with the id "+ id +" not found");
    }
}
