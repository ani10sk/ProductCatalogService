package com.example.productcatalogservice.models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Product extends BaseModel{
    private Long id;

    private String title;

    private String imageUrl;

    private String description;

    private Double price;

    private Category category;

    private String sellerName;

    private Boolean isSaleSpecific; // Special field
}
