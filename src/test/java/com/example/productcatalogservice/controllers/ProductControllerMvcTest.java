package com.example.productcatalogservice.controllers;

import com.example.productcatalogservice.dtos.ProductDTO;
import com.example.productcatalogservice.models.Product;
import com.example.productcatalogservice.service.IProductService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.servlet.support.WebContentGenerator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProductController.class)
public class ProductControllerMvcTest {
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private IProductService productService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void test_getAllProducts_RunsSuccessfully() throws Exception {
        //Arrange
        Product product1 = new Product();
        product1.setTitle("Product 1");
        product1.setId(1L);
        List<Product> products = new ArrayList<>();
        products.add(product1);
        when(productService.getAllProducts()).thenReturn(products);

        ProductDTO productDTO = new ProductDTO();
        productDTO.setTitle("Product 1");
        productDTO.setId(product1.getId());
        List<ProductDTO> productDTOs = new ArrayList<>(Arrays.asList(productDTO));
        String expectedResponse =
                objectMapper.writeValueAsString(productDTOs);
        mockMvc.perform(get("/products")).andExpect(status().isOk());
        mockMvc.perform(get("/products")).andExpect(status().isOk()).
                andExpect(content().string(expectedResponse));
    }
}
