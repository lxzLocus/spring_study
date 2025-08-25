package com.restapi.recipe.dto;

public class RecipeResponse {
    private String message;
    private Object recipe; // 単一レシピまたはリスト
    private String required; // エラー時の必須フィールド
    
    // 成功時のコンストラクタ
    public RecipeResponse(String message, Object recipe) {
        this.message = message;
        this.recipe = recipe;
    }
    
    // エラー時のコンストラクタ
    public RecipeResponse(String message, String required) {
        this.message = message;
        this.required = required;
    }
    
    // Getters and Setters
    public String getMessage() {
        return message;
    }
    
    public void setMessage(String message) {
        this.message = message;
    }
    
    public Object getRecipe() {
        return recipe;
    }
    
    public void setRecipe(Object recipe) {
        this.recipe = recipe;
    }
    
    public String getRequired() {
        return required;
    }
    
    public void setRequired(String required) {
        this.required = required;
    }
}
