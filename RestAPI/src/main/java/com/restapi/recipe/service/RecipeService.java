package com.restapi.recipe.service;

import com.restapi.recipe.entity.Recipe;
import com.restapi.recipe.repository.RecipeRepository;
import com.restapi.recipe.exception.RecipeValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecipeService {

    @Autowired
    private RecipeRepository recipeRepository;

    //レシピを作成
    public Recipe createRecipe(Recipe recipe) {
        // JSコードと同様のバリデーション
        validateRecipeFields(recipe);
        
        return recipeRepository.save(recipe);
    }

    //全レシピ一覧を取得
    public List<Recipe> getAllRecipes() {
        return recipeRepository.findAllByOrderByCreatedAtDesc();
    }

    //指定レシピをIDで取得
    public Recipe getRecipeById(Long id) {
        return recipeRepository.findById(id).orElse(null);
    }

    //指定レシピをIDで更新
    public Recipe updateRecipe(Long id, Recipe recipe) {
        // 既存のレシピが存在するかチェック
        if (!recipeRepository.existsById(id)) {
            return null;
        }
        
        // バリデーション
        validateRecipeFields(recipe);
        
        recipe.setId(id);
        return recipeRepository.save(recipe);
    }

    // 指定レシピをIDで削除
    public boolean deleteRecipe(Long id) {
        if (recipeRepository.existsById(id)) {
            recipeRepository.deleteById(id);
            return true;
        }
        return false;
    }
    
    // JSコードのバリデーションロジックを再現
    private void validateRecipeFields(Recipe recipe) {
        if (recipe.getTitle() == null || recipe.getTitle().trim().isEmpty() ||
            recipe.getMakingTime() == null || recipe.getMakingTime().trim().isEmpty() ||
            recipe.getServes() == null || recipe.getServes().trim().isEmpty() ||
            recipe.getIngredients() == null || recipe.getIngredients().trim().isEmpty() ||
            recipe.getCost() == null) {
            
            throw new RecipeValidationException(
                "Recipe creation failed!",
                "title, making_time, serves, ingredients, cost"
            );
        }
    }
}
