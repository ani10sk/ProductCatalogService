package com.example.productcatalogservice.controllers;

import com.example.productcatalogservice.dtos.CategoryDTO;
import com.example.productcatalogservice.dtos.ProductDTO;
import com.example.productcatalogservice.models.Category;
import com.example.productcatalogservice.models.Product;
import com.example.productcatalogservice.models.Status;
import com.example.productcatalogservice.service.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    @Autowired
//    @Qualifier("storageProductService")
    private IProductService productService;

    @GetMapping
    public ResponseEntity<List<ProductDTO>> getAllProducts() {
        List<Product> products = productService.getAllProducts();
        List<ProductDTO> productDTOs = new ArrayList<>();
        for (Product product : products) {
            productDTOs.add(from(product));
        }
        return new ResponseEntity<>(productDTOs, HttpStatus.OK);
    }

    @GetMapping("{id}")
    public ResponseEntity<ProductDTO> getProductById(@PathVariable("id") Long productId) {
        if (productId <= 0) {
//            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
            throw new IllegalArgumentException("Please enter a valid product ID");
        }
        Product product = productService.getProductById(productId);
        if (product != null) {
            ProductDTO productDTO = from(product);
            return new ResponseEntity<>(productDTO, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping
    public ProductDTO addProduct(@RequestBody ProductDTO productDTO) {
        Product product = productService.createProduct(from(productDTO));
        return from(product);
    }

    @PutMapping("{id}")
    public ProductDTO updateProduct(@PathVariable("id") Long productId, @RequestBody ProductDTO productDTO) {
        Product product = from(productDTO);
        Product responseProduct = productService.replaceProduct(productId, product);
        return from(responseProduct);
    }

    @DeleteMapping("{id}")
    public void deleteProduct(@PathVariable("id") Long productId) {
        productService.deleteProductById(productId);
    }

    private Product from(ProductDTO productDTO) {
        Product product = new Product();
        product.setId(productDTO.getId());
        product.setTitle(productDTO.getTitle());
        product.setPrice(productDTO.getPrice());
        product.setDescription(productDTO.getDescription());
        product.setImageUrl(productDTO.getImageUrl());
        if (productDTO.getCategory() != null) {
            Category category = new Category();
            category.setId(productDTO.getCategory().getId());
            category.setCreatedAt(new Date());
            category.setLastUpdatedAt(new Date());
            category.setTitle(productDTO.getCategory().getTitle());
            category.setDescription(productDTO.getCategory().getDescription());
            product.setCategory(category);
        }
        return product;
    }

    private ProductDTO from(Product  product) {
        ProductDTO productDTO = new ProductDTO();
        productDTO.setPrice(product.getPrice());
        productDTO.setTitle(product.getTitle());
        productDTO.setId(product.getId());
        productDTO.setDescription(product.getDescription());
        productDTO.setImageUrl(product.getImageUrl());
        if (product.getCategory() != null) {
            CategoryDTO categoryDTO = new CategoryDTO();
            categoryDTO.setTitle(product.getCategory().getTitle());
            categoryDTO.setId(product.getCategory().getId());
            categoryDTO.setDescription(product.getCategory().getDescription());
            productDTO.setCategory(categoryDTO);
        };
        return productDTO;
    }
}
