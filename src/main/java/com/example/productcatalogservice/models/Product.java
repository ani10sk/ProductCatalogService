package com.example.productcatalogservice.models;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Product extends BaseModel{
    private String title;

    private String imageUrl;

    private String description;

    private Double price;

    @ManyToOne(cascade = CascadeType.PERSIST)
    private Category category;

    private String sellerName;

    private Boolean isSaleSpecific; // Special field
}
