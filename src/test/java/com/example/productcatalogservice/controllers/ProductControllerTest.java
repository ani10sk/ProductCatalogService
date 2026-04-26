package com.example.productcatalogservice.controllers;

import com.example.productcatalogservice.dtos.ProductDTO;
import com.example.productcatalogservice.models.Product;
import com.example.productcatalogservice.service.IProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@SpringBootTest
class ProductControllerTest {
    @Autowired
    private ProductController productController;

    @MockBean
    private IProductService  productService;

    @Test
    public void test_getProductById_WithValidProductId_ReturnsProductSuccessfully() {
        //Arrange
        Product product = new Product();
        Long productId = 1L;
        product.setId(1L);
        product.setTitle("Title");
        product.setDescription("Description");
        when(productService.getProductById(productId)).thenReturn(product);
        //Act
        ResponseEntity<ProductDTO> productDTOResponseEntity = productController.getProductById(productId);
        //Assert
        assertNotNull(productDTOResponseEntity);
        assertNotNull(productDTOResponseEntity.getBody());
        assertEquals(HttpStatus.OK, productDTOResponseEntity.getStatusCode());
        assertEquals(productId, productDTOResponseEntity.getBody().getId());
    }

    @Test
    public void test_getProductById_WithNegativeProductId_ReturnsIllegalArgumentException() {
        //Arrange
        //Act  //Assert
        Exception exception = assertThrows(IllegalArgumentException.class,
                () -> productController.getProductById(-1L));
        assertEquals("Please enter a valid product ID", exception.getMessage());
    }

    @Test
    public void test_getProductById_WhenProductServiceThrowsRunTimeException_ReturnsRunTimeException() {
        //Arrange
        Exception runTimeException = new RuntimeException("product service exception");
        when(productService.getProductById(1L)).thenThrow(runTimeException);
        //Act
        //Assert
        Exception exception = assertThrows(RuntimeException.class,
                () -> productController.getProductById(1L));
        assertEquals("product service exception", exception.getMessage());
    }
}