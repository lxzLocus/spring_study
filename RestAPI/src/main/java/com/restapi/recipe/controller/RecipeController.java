package com.restapi.recipe.controller;

import com.restapi.recipe.entity.Recipe;
import com.restapi.recipe.service.RecipeService;
import com.restapi.recipe.dto.RecipeResponse;
import com.restapi.recipe.exception.RecipeValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/")
public class RecipeController {

    @Autowired
    private RecipeService recipeService;

    // レシピを作成（JSコードのレスポンス形式に対応）
    @PostMapping("/recipes")
    public ResponseEntity<RecipeResponse> createRecipe(@RequestBody Recipe recipe) {
        try {
            Recipe createdRecipe = recipeService.createRecipe(recipe);
            
            // JSコードと同様のレスポンス形式
            RecipeResponse response = new RecipeResponse(
                "Recipe successfully created!",
                Arrays.asList(createdRecipe)
            );
            
            return ResponseEntity.ok(response);
            
        } catch (RecipeValidationException e) {
            RecipeResponse errorResponse = new RecipeResponse(
                e.getMessage(),
                e.getRequiredFields()
            );
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
        }
    }

    // 全レシピを返す
    @GetMapping("/recipes")
    public ResponseEntity<Map<String, Object>> getAllRecipes() {
        List<Recipe> recipes = recipeService.getAllRecipes();
        
        return ResponseEntity.ok(Map.of(
            "recipes", recipes
        ));
    }

    // 指定レシピを一つ返す
    @GetMapping("/recipes/{id}")
    public ResponseEntity<Object> getRecipeById(@PathVariable Long id) {
        Recipe recipe = recipeService.getRecipeById(id);
        
        if (recipe == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("message", "No Recipe found"));
        }
        
        return ResponseEntity.ok(Map.of(
            "message", "Recipe details by id",
            "recipe", Arrays.asList(recipe)
        ));
    }

    // 指定レシピを更新
    @PutMapping("/recipes/{id}")
    public ResponseEntity<RecipeResponse> updateRecipe(@PathVariable Long id, @RequestBody Recipe recipe) {
        try {
            Recipe updatedRecipe = recipeService.updateRecipe(id, recipe);
            
            if (updatedRecipe == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new RecipeResponse("No Recipe found", ""));
            }
            
            RecipeResponse response = new RecipeResponse(
                "Recipe successfully updated!",
                Arrays.asList(updatedRecipe)
            );
            
            return ResponseEntity.ok(response);
            
        } catch (RecipeValidationException e) {
            RecipeResponse errorResponse = new RecipeResponse(
                e.getMessage(),
                e.getRequiredFields()
            );
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
        }
    }

    // 指定レシピを削除
    @DeleteMapping("/recipes/{id}")
    public ResponseEntity<Map<String, String>> deleteRecipe(@PathVariable Long id) {
        boolean deleted = recipeService.deleteRecipe(id);
        
        if (deleted) {
            return ResponseEntity.ok(Map.of("message", "Recipe successfully removed!"));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("message", "No Recipe found"));
        }
    }
    
    // 検索機能の追加
    @GetMapping("/recipes/search")
    public ResponseEntity<Map<String, Object>> searchRecipes(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String ingredients,
            @RequestParam(required = false) Integer maxCost) {
        
        List<Recipe> recipes = recipeService.searchRecipesWithFilters(title, ingredients, maxCost);
        
        return ResponseEntity.ok(Map.of(
            "recipes", recipes,
            "count", recipes.size()
        ));
    }
}