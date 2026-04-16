package com.example.productcatalogservice.dtos;

import com.example.productcatalogservice.models.Category;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductDTO {
    private Long id;

    private String title;

    private String imageUrl;

    private String description;

    private Double price;

    private CategoryDTO category;

    private String sellerName;
}
