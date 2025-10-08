package com.example.gamecatalogservice.game_catalog.games.model;

import com.example.gamecatalogservice.game_catalog.categories.model.CategoryModel;
import com.example.gamecatalogservice.game_catalog.countries.model.CountryModel;
import com.example.gamecatalogservice.game_catalog.developers.model.DeveloperModel;
import com.example.gamecatalogservice.game_catalog.systemRequirements.model.RequirmentModel;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "games")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class GamesModel {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Название игры не может быть пустым")
    @Size(min = 2, max = 200, message = "Название должно содержать от 2 до 200 символов")
    @Column(name = "title", nullable = false, length = 200)
    private String title;
    
    @Size(max = 2000, message = "Описание не должно превышать 2000 символов")
    @Column(name = "description", length = 2000)
    private String description;
    
    @NotNull(message = "Цена не может быть пустой")
    @DecimalMin(value = "0.0", inclusive = false, message = "Цена должна быть больше 0")
    @Column(name = "price", nullable = false, precision = 10, scale = 2)
    private BigDecimal price;
    
    @NotNull(message = "Разработчик не может быть пустым")
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "developer_id", nullable = false)
    private DeveloperModel developer;
    
    @NotNull(message = "Страна активации не может быть пустой")
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "country_id", nullable = false)
    private CountryModel country;
    
    @Column(name = "release_date")
    private LocalDate releaseDate;
    
    @NotNull(message = "Категория не может быть пустой")
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "category_id", nullable = false)
    private CategoryModel category;
    
    @Size(max = 500, message = "URL изображения не должен превышать 500 символов")
    @Column(name = "image_url", length = 500)
    private String imageUrl;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "system_requirements_id")
    private RequirmentModel systemRequirements;
    
    public GamesModel() {}
    
    public GamesModel(String title, String description, BigDecimal price, DeveloperModel developer, 
                     CountryModel country, LocalDate releaseDate, CategoryModel category, 
                     String imageUrl, RequirmentModel systemRequirements) {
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
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public BigDecimal getPrice() {
        return price;
    }
    
    public void setPrice(BigDecimal price) {
        this.price = price;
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
    
    public RequirmentModel getSystemRequirements() {
        return systemRequirements;
    }
    
    public void setSystemRequirements(RequirmentModel systemRequirements) {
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
