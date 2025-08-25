package com.restapi.recipe.config;

import com.restapi.recipe.entity.Recipe;
import com.restapi.recipe.repository.RecipeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private RecipeRepository recipeRepository;

    @Override
    public void run(String... args) throws Exception {
        // データベースが空の場合のみ初期データを投入
        if (recipeRepository.count() == 0) {
            initializeData();
        }
    }

    private void initializeData() {
        // 初期データの作成
        Recipe recipe1 = new Recipe("チキンカレー", "45分", "4人", "玉ねぎ,肉,スパイス", 1000);
        Recipe recipe2 = new Recipe("オムライス", "30分", "2人", "玉ねぎ,卵,スパイス,醤油", 700);
        Recipe recipe3 = new Recipe("ハンバーグ", "25分", "2人", "ひき肉,玉ねぎ,パン粉,卵", 800);
        Recipe recipe4 = new Recipe("パスタ", "15分", "1人", "パスタ,トマト,にんにく,オリーブオイル", 400);

        // データベースに保存
        recipeRepository.save(recipe1);
        recipeRepository.save(recipe2);
        recipeRepository.save(recipe3);
        recipeRepository.save(recipe4);

        System.out.println("初期データを投入しました。");
    }
}
