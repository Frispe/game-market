package com.example.adminpanelservice.model;

public class CountryModel {
    private Long id;
    private String name;

    // Конструкторы
    public CountryModel() {}

    public CountryModel(String name) {
        this.name = name;
    }

    // Геттеры и сеттеры
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "CountryModel{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}