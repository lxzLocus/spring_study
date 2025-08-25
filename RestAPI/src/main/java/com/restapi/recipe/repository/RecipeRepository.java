package com.restapi.recipe.repository;

import com.restapi.recipe.entity.Recipe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RecipeRepository extends JpaRepository<Recipe, Long> {
    
    // タイトルで検索（部分一致）
    List<Recipe> findByTitleContainingIgnoreCase(String title);
    
    // 材料で検索（部分一致）
    List<Recipe> findByIngredientsContainingIgnoreCase(String ingredients);
    
    // 費用の範囲で検索
    List<Recipe> findByCostBetween(Integer minCost, Integer maxCost);
    
    // 費用以下で検索
    List<Recipe> findByCostLessThanEqual(Integer maxCost);
    
    // 作成日時の降順で全件取得
    List<Recipe> findAllByOrderByCreatedAtDesc();
    
    // 更新日時の降順で全件取得
    List<Recipe> findAllByOrderByUpdatedAtDesc();
    
    // カスタムクエリの例：複数条件での検索
    @Query("SELECT r FROM Recipe r WHERE " +
           "(:title IS NULL OR LOWER(r.title) LIKE LOWER(CONCAT('%', :title, '%'))) AND " +
           "(:ingredients IS NULL OR LOWER(r.ingredients) LIKE LOWER(CONCAT('%', :ingredients, '%'))) AND " +
           "(:maxCost IS NULL OR r.cost <= :maxCost)")
    List<Recipe> findRecipesWithFilters(@Param("title") String title, 
                                      @Param("ingredients") String ingredients, 
                                      @Param("maxCost") Integer maxCost);
    
    // レシピの存在確認（タイトルで）
    boolean existsByTitle(String title);
    
    // 人数分での検索
    List<Recipe> findByServesContainingIgnoreCase(String serves);
}