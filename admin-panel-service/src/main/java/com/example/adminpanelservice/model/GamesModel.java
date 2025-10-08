package com.example.adminpanelservice.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class GamesModel {
    private Long id;
    private String title;
    private String description;
    private BigDecimal price;
    private DeveloperModel developer;
    private CountryModel country;
    private LocalDate releaseDate;
    private CategoryModel category;
    private String imageUrl;
    private RequirementModel systemRequirements;

    // Конструкторы
    public GamesModel() {}

    public GamesModel(String title, String description, BigDecimal price, DeveloperModel developer, 
                     CountryModel country, LocalDate releaseDate, CategoryModel category, 
                     String imageUrl, RequirementModel systemRequirements) {
        this.title = title;
        this.description = description;
        this.price = price;
        this.developer = developer;
        this.country = country;
        this.releaseDate = releaseDate;
        this.category = category;
        this.imageUrl = imageUrl;
        this.systemRequirements = systemRequirements;
    }

    // Геттеры и сеттеры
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

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public DeveloperModel getDeveloper() {
        return developer;
    }

    public void setDeveloper(DeveloperModel developer) {
        this.developer = developer;
    }

    public CountryModel getCountry() {
        return country;
    }

    public void setCountry(CountryModel country) {
        this.country = country;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    public CategoryModel getCategory() {
        return category;
    }

    public void setCategory(CategoryModel category) {
        this.category = category;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public RequirementModel getSystemRequirements() {
        return systemRequirements;
    }

    public void setSystemRequirements(RequirementModel systemRequirements) {
        this.systemRequirements = systemRequirements;
    }

    @Override
    public String toString() {
        return "GamesModel{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", price=" + price +
                ", developer=" + (developer != null ? developer.getName() : null) +
                ", country=" + (country != null ? country.getName() : null) +
                ", releaseDate=" + releaseDate +
                ", category=" + (category != null ? category.getName() : null) +
                ", imageUrl='" + imageUrl + '\'' +
                '}';
    }
}

