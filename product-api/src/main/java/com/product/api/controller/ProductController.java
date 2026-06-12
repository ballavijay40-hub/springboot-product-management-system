package com.product.api.controller;

import com.product.api.dto.ProductRequestDTO;
import com.product.api.dto.ProductResponseDTO;
import com.product.api.response.PageResponse;
import com.product.api.service.ProductService;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService){
        this.productService=productService;
    }

    @PostMapping
    public ResponseEntity<ProductResponseDTO> createProduct(@RequestBody ProductRequestDTO request){
        ProductResponseDTO response=productService.createProduct(request);
//        return  ResponseEntity.status(HttpStatus.CREATED).body(response);
        return ResponseEntity.created(URI.create("/products/"+response.getId())).body(response);
    }

    @GetMapping
    public PageResponse<ProductResponseDTO> getAllProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size){
            Page<ProductResponseDTO> productPage=productService.getAllProducts(page,size);

            return new PageResponse<>(
                    productPage.getContent(),
                    productPage.getNumber(),
                    productPage.getTotalPages(),
                    productPage.getTotalElements()
            );

    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> getById(@PathVariable Long id){
        ProductResponseDTO response=productService.getById(id);
//        return ResponseEntity.status(HttpStatus.OK).body(response);
        return ResponseEntity.ok(response);

    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> updateById(@PathVariable Long id,@RequestBody ProductRequestDTO request){
        ProductResponseDTO response=productService.updateById(id,request);
//        return ResponseEntity.status(HttpStatus.OK).body(response);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id){
        productService.deleteById(id);
//        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        return ResponseEntity.noContent().build();

    }
}
