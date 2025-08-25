package com.restapi.recipe.exception;

public class RecipeValidationException extends RuntimeException {
    private String requiredFields;
    
    public RecipeValidationException(String message, String requiredFields) {
        super(message);
        this.requiredFields = requiredFields;
    }
    
    public String getRequiredFields() {
        return requiredFields;
    }
}
