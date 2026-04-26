package com.example.productcatalogservice.repos;

import com.example.productcatalogservice.models.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CategoryRepo extends JpaRepository<Category,Long> {
    @Override
    Optional<Category> findById(Long id);
}
