package com.meta.productmanagementsystem.mapper;

import com.meta.productmanagementsystem.dto.ProductRequest;
import com.meta.productmanagementsystem.dto.ProductResponse;
import com.meta.productmanagementsystem.entity.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public Product toEntity(ProductRequest request){

        Product product = new Product();

        product.setName(request.name());
        product.setPrice(Long.valueOf(request.price()));
        product.setQuantity((int) request.quantity());

        return product;

    }

    public ProductResponse toResponse(Product product){
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getQuantity()
        );
    }

}
