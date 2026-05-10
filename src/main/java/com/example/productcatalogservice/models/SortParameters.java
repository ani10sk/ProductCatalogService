package com.example.productcatalogservice.models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SortParameters {
    private String sortParameter;
    private SortOrder sortOrder;
}
