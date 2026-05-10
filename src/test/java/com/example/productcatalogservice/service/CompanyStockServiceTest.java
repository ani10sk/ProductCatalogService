package com.example.productcatalogservice.service;

import com.example.productcatalogservice.model.NewsTest;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

@SpringBootTest
public class CompanyStockServiceTest {
    @Autowired
    private RestTemplateBuilder restTemplateBuilder;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void getStockNews() throws IOException {
        RestTemplate restTemplate = restTemplateBuilder.build();

        // Build headers if needed
        HttpHeaders headers = new HttpHeaders();
        headers.set("x-rapidapi-key", "ee7a81b606mshc9f60b4a30d9313p1d6b68jsn1d2ef1b5d0fc");
        headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));

        HttpEntity<String> entity = new HttpEntity<>(headers);

        // Build URL with query parameters
        String url = "https://real-time-finance-data.p.rapidapi.com/stock-news?symbol={symbol}";
        String symbol = "AAPL%3ANASDAQ";
        ResponseEntity<String> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                entity,
                String.class,
                symbol
        );
        JsonNode root = objectMapper.readTree(response.getBody());
        JsonNode newsNode = root.path("data").path("news");
        List<NewsTest> newsTests = objectMapper.readerForListOf(NewsTest.class).readValue(newsNode);
        System.out.println(newsTests);
    }
}
