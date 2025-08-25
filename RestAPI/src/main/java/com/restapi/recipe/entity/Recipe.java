package com.restapi.recipe.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "recipes")
public class Recipe {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "title", nullable = false, length = 100)
    private String title;
    
    @Column(name = "making_time", nullable = false, length = 100)
    private String makingTime;
    
    @Column(name = "serves", nullable = false, length = 100)
    private String serves;
    
    @Column(name = "ingredients", nullable = false, length = 300)
    private String ingredients;
    
    @Column(name = "cost", nullable = false)
    private Integer cost;
    
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
    
    // デフォルトコンストラクタ
    public Recipe() {}
    
    // 引数ありコンストラクタ
    public Recipe(String title, String makingTime, String serves, String ingredients, Integer cost) {
        this.title = title;
        this.makingTime = makingTime;
        this.serves = serves;
        this.ingredients = ingredients;
        this.cost = cost;
    }
    
    // 保存前に自動的に実行される
    @PrePersist
    protected void onCreate() {
        LocalDateTime now = LocalDateTime.now();
        this.createdAt = now;
        this.updatedAt = now;
    }
    
    // 更新前に自動的に実行される
    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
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
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
