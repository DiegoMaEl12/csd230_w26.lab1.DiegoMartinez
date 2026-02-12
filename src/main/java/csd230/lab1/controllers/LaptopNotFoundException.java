package csd230.lab1.controllers;

public class LaptopNotFoundException extends RuntimeException {
    public LaptopNotFoundException(Long id) {
        super("Laptop with id " + id + " not found");
    }
}
