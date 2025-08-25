package com.restapi.recipe.exception;

public class RecipeNotFoundException extends RuntimeException {
    public RecipeNotFoundException(String message) {
        super(message);
    }
    
    public RecipeNotFoundException(Long id) {
        super("Recipe with id " + id + " not found");
    }
}
