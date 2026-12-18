package com.meta.productmanagementsystem.service;

import com.meta.productmanagementsystem.dto.ProductRequest;
import com.meta.productmanagementsystem.dto.ProductResponse;
import com.meta.productmanagementsystem.entity.Product;
import com.meta.productmanagementsystem.mapper.ProductMapper;
import com.meta.productmanagementsystem.repository.ProductRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private static  ProductRepository productRepository;
    private static ProductMapper productMapper;
    //CREATE OR UPDATE METHOD
    public static ProductResponse createProduct(@Valid ProductRequest request) {
        Product product = productMapper.toEntity(request);
        Product saveProduct=  productRepository.save(product);
        return productMapper.toResponse(saveProduct);
    }
    //GET ALL PRODUCT METHOD
    public List<ProductResponse> getAllProduct() {

         return productRepository.findAll().stream().map(productMapper::toResponse).toList();
    }

    //DELETE METHOD
    public void deleteProduct(Integer id) {
        productRepository.deleteById(id);
    }
}
