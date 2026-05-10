package com.example.productcatalogservice.service;

import com.example.productcatalogservice.dtos.SearchRequestDTO;
import com.example.productcatalogservice.models.Product;
import com.example.productcatalogservice.models.SortParameters;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public interface ISearchService {
    Page<Product> searchProducts(String searchTerm, Integer pageNumber, Integer pageSize,
                                 List<SortParameters> sortParameters);
}
