package com.example.demo;

public class PersonNotFoundException extends RuntimeException {

    public PersonNotFoundException(int index) {
        super("Person with index " + index + " not found");
    }
}
