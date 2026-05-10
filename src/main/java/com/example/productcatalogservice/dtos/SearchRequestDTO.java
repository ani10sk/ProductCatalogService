package com.example.productcatalogservice.dtos;

import com.example.productcatalogservice.models.SortParameters;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class SearchRequestDTO {
    private String searchTerm;
    private Integer pageSize;
    private Integer pageNumber;
    private List<SortParameters> sortParameters = new ArrayList<>();
}
