package com.example.productcatalogservice.service;

import com.example.productcatalogservice.dtos.FakeStoreProductDTO;
import com.example.productcatalogservice.dtos.ProductDTO;
import com.example.productcatalogservice.models.Category;
import com.example.productcatalogservice.models.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RequestCallback;
import org.springframework.web.client.ResponseExtractor;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class ProductService implements IProductService{
    @Autowired
    private RestTemplateBuilder builder;

    @Override
    public Product getProductById(Long id) {
        RestTemplate restTemplate = builder.build();
//        FakeStoreProductDTO fakeStoreProductDTO =
//                restTemplate.getForObject("https://fakestoreapi.com/products/{id}",
//                        FakeStoreProductDTO.class, id);
//        ResponseEntity<FakeStoreProductDTO> fakeStoreProductDTOResponseEntity =
//                restTemplate.getForEntity("https://fakestoreapi.com/products/{id}",
//                        FakeStoreProductDTO.class, id);
        ResponseEntity<FakeStoreProductDTO> fakeStoreProductDTOResponseEntity =
                requestForEntity(HttpMethod.GET, "https://fakestoreapi.com/products/{id}", null,
                        FakeStoreProductDTO.class, id);
        if (validateFakeStoreResponse(fakeStoreProductDTOResponseEntity)) {
            return from(fakeStoreProductDTOResponseEntity.getBody());
        }
        return null;
    }

    @Override
    public List<Product> getAllProducts() {
        return List.of();
    }

    @Override
    public Product createProduct(Product product) {
        return null;
    }

    @Override
    public Product replaceProduct(Long id, Product product) {
        FakeStoreProductDTO inputFakeStoreProductDTO = from(product);
        ResponseEntity<FakeStoreProductDTO> fakeStoreProductDTOResponseEntity =
                requestForEntity(HttpMethod.PUT, "https://fakestoreapi.com/products/{id}",
                        inputFakeStoreProductDTO, FakeStoreProductDTO.class, id);
        if (validateFakeStoreResponse(fakeStoreProductDTOResponseEntity)) {
            return from(fakeStoreProductDTOResponseEntity.getBody());
        }
        return null;
    }

    private  <T> ResponseEntity<T> requestForEntity(HttpMethod httpMethod, String url,
                                                    @Nullable Object request, Class<T> responseType,
                                                    Object... uriVariables) throws RestClientException {
        RestTemplate restTemplate = builder.build();
        RequestCallback requestCallback = restTemplate.httpEntityCallback(request, responseType);
        ResponseExtractor<ResponseEntity<T>> responseExtractor = restTemplate.responseEntityExtractor(responseType);
        return restTemplate.execute(url, httpMethod, requestCallback, responseExtractor, uriVariables);
    }

    @Override
    public void deleteProductById(Long id) {

    }

    private Boolean validateFakeStoreResponse(ResponseEntity<FakeStoreProductDTO> fakeStoreProductDTOResponseEntity) {
        if (fakeStoreProductDTOResponseEntity.hasBody() &&
                fakeStoreProductDTOResponseEntity.getStatusCode().equals(HttpStatusCode.valueOf(200))) {
            return true;
        }
        return false;
    }

    private FakeStoreProductDTO from(Product product) {
        FakeStoreProductDTO fakeStoreProductDTO = new FakeStoreProductDTO();
        fakeStoreProductDTO.setId(product.getId());
        fakeStoreProductDTO.setTitle(product.getTitle());
        if (product.getCategory() != null) {
            fakeStoreProductDTO.setCategory(product.getCategory().getTitle());
        }
        fakeStoreProductDTO.setImage(product.getImageUrl());
        fakeStoreProductDTO.setDescription(product.getDescription());
        fakeStoreProductDTO.setPrice(product.getPrice());
        if (product.getCategory() != null) {
            fakeStoreProductDTO.setCategory(product.getCategory().getTitle());
        }
        return fakeStoreProductDTO;
    }

    private Product from(FakeStoreProductDTO fakeStoreProductDTO) {
        Product product = new Product();
        product.setId(fakeStoreProductDTO.getId());
        product.setTitle(fakeStoreProductDTO.getTitle());
        product.setDescription(fakeStoreProductDTO.getDescription());
        product.setPrice(fakeStoreProductDTO.getPrice());
        product.setImageUrl(fakeStoreProductDTO.getImage());
        Category category = new Category();
        category.setTitle(fakeStoreProductDTO.getCategory());
        product.setCategory(category);
        return product;
    }
}
