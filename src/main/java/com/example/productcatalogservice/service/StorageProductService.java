package com.example.productcatalogservice.service;

import com.example.productcatalogservice.dtos.FakeStoreProductDTO;
import com.example.productcatalogservice.exceptions.ProductAlreadyExistsException;
import com.example.productcatalogservice.exceptions.ProductNotFoundException;
import com.example.productcatalogservice.models.Product;
import com.example.productcatalogservice.models.Status;
import com.example.productcatalogservice.repos.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
@Primary
public class StorageProductService implements IProductService{
    @Autowired
    private ProductRepo productRepo;

    @Override
    public Product getProductById(Long id) {
        Optional<Product> productOptional = productRepo.findById(id);
        if (productOptional.isPresent()) {
            return productOptional.get();
        }
        // Here we can throw an exception also
        return null;
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }

    @Override
    public Product createProduct(Product product) {
        Optional<Product> productOptional = productRepo.findById(product.getId());

        if (productOptional.isEmpty()) {
            product.setCreatedAt(new Date());
            product.setLastUpdatedAt(new Date());
            product.setStatus(Status.ACTIVE);
            return productRepo.save(product);
        } else {
            throw new ProductAlreadyExistsException("Please try some other product");
        }
    }

    @Override
    public Product replaceProduct(Long id, Product product) {
        Optional<Product> productOptional = productRepo.findById(id);
        product.setId(id);
        if (productOptional.isPresent()) {
            product.setLastUpdatedAt(new Date());
            product.setCreatedAt(productOptional.get().getCreatedAt());
            product.setStatus(productOptional.get().getStatus());
            return productRepo.save(product);
        } else {
            throw new ProductNotFoundException("Product not found");
        }
    }

    @Override
    public void deleteProductById(Long id) {
        Optional<Product> productOptional = productRepo.findById(id);
        if (productOptional.isPresent()) {
            Product product = productOptional.get();
            if (product.getStatus() == Status.ACTIVE) {
                product.setStatus(Status.INACTIVE);
                product.setLastUpdatedAt(new Date());
                productRepo.save(product);
            } else {
                productRepo.deleteById(id);
            }
        } else {
            throw new ProductNotFoundException("Product not found");
        }
    }
}
