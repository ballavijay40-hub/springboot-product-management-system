package com.product.api.service;

import com.product.api.dto.ProductRequestDTO;
import com.product.api.dto.ProductResponseDTO;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ProductService {
    //creating
    ProductResponseDTO createProduct(ProductRequestDTO dto);

    //getAllProducts
    public Page<ProductResponseDTO> getAllProducts(int page ,int size);

    //deletebyid
    void deleteById(Long id);

    //getbyid
    ProductResponseDTO getById(Long id);

    //updateProduct
    ProductResponseDTO updateById(Long id,ProductRequestDTO dto);


}
