package com.examly.springapp.model;

import jakarta.persistence.*;

@Entity
public class Suggestion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long suggestionId;

    private String suggestionText;
    private Long userId;

    //@ManyToOne
    //@JoinColumn(name = "product_id")
    private Long productId;

    public Suggestion() {}

    public Suggestion(String suggestionText, Long userId, Long productId) {
        this.suggestionText = suggestionText;
        this.userId = userId;
        this.productId = productId;
    }

    public Long getSuggestionId() {
        return suggestionId;
    }

    public void setSuggestionId(Long suggestionId) {
        this.suggestionId = suggestionId;
    }

    public String getSuggestionText() {
        return suggestionText;
    }

    public void setSuggestionText(String suggestionText) {
        this.suggestionText = suggestionText;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }
}
