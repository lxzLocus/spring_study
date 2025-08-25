package com.restapi.recipe.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class RecipeRequest {
    
    @NotBlank(message = "Title is required")
    private String title;
    
    @NotBlank(message = "Making time is required")
    private String makingTime;
    
    @NotBlank(message = "Serves is required")
    private String serves;
    
    @NotBlank(message = "Ingredients is required")
    private String ingredients;
    
    @NotNull(message = "Cost is required")
    private Integer cost;
    
    // Constructors
    public RecipeRequest() {}
    
    public RecipeRequest(String title, String makingTime, String serves, String ingredients, Integer cost) {
        this.title = title;
        this.makingTime = makingTime;
        this.serves = serves;
        this.ingredients = ingredients;
        this.cost = cost;
    }
    
    // Getters and Setters
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getMakingTime() {
        return makingTime;
    }
    
    public void setMakingTime(String makingTime) {
        this.makingTime = makingTime;
    }
    
    public String getServes() {
        return serves;
    }
    
    public void setServes(String serves) {
        this.serves = serves;
    }
    
    public String getIngredients() {
        return ingredients;
    }
    
    public void setIngredients(String ingredients) {
        this.ingredients = ingredients;
    }
    
    public Integer getCost() {
        return cost;
    }
    
    public void setCost(Integer cost) {
        this.cost = cost;
    }
}
