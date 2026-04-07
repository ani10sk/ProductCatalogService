package com.example.productcatalogservice.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FakeStoreProductDTO {
    Long id;

    String title;

    String description;

    String category;

    String image;

    Double price;
}
