package com.example.productcatalogservice.service;

import com.example.productcatalogservice.models.Product;
import com.example.productcatalogservice.models.SortOrder;
import com.example.productcatalogservice.models.SortParameters;
import com.example.productcatalogservice.repos.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SearchService implements ISearchService {
    @Autowired
    private ProductRepo productRepo;

    @Override
    public Page<Product> searchProducts(String searchTerm, Integer pageNumber, Integer pageSize,
                                        List<SortParameters> sortParameters) {
        Sort finalSort = Sort.by(Sort.Direction.ASC, "id");
        for (int i = 0; i < sortParameters.size(); i++) {
            if (i == 0) {
                if (sortParameters.get(i).getSortOrder() == SortOrder.HIGH_TO_LOW) {
                    finalSort = Sort.by(Sort.Direction.DESC, sortParameters.get(i).getSortParameter());
                } else {
                    finalSort = Sort.by(Sort.Direction.ASC, sortParameters.get(i).getSortParameter());
                }
            } else {
                if (sortParameters.get(i).getSortOrder() == SortOrder.HIGH_TO_LOW) {
                    finalSort = finalSort.and(Sort.by(Sort.Direction.DESC, sortParameters.get(i).getSortParameter()));
                } else {
                    finalSort = finalSort.and(Sort.by(Sort.Direction.ASC, sortParameters.get(i).getSortParameter()));
                }
            }
        }
//        Sort sortByPriceAscending = Sort.by(Sort.Direction.ASC, "price");
//        Sort sortByIdDescending = Sort.by(Sort.Direction.DESC, "id");
//        Sort finalSort = sortByPriceAscending.and(sortByIdDescending);
        return productRepo.findProductsByDescriptionContaining(searchTerm, PageRequest.of(pageNumber, pageSize, finalSort));
    }
}
