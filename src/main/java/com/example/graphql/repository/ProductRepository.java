package com.example.graphql.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.graphql.entity.Category;
import com.example.graphql.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findAllByOrderByPriceAsc();
    List<Product> findByUser_Category_Id(Long categoryId);

}