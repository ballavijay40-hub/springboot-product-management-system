package com.product.api.service;

import com.product.api.dto.ProductRequestDTO;
import com.product.api.dto.ProductResponseDTO;
import com.product.api.entity.Product;
import com.product.api.exception.ProductNotFoundException;
import com.product.api.repository.ProductRepository;

import org.springframework.data.domain.Page;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.querydsl.QPageRequest;
import org.springframework.stereotype.Service;



@Service
public class ProductServiceImp implements ProductService{
    private final ProductRepository productRepository;
    public ProductServiceImp(ProductRepository productRepository){
        this.productRepository=productRepository;
    }

    @Override
    public ProductResponseDTO createProduct(ProductRequestDTO dto){
        Product product=new Product();
        product.setName(dto.getName());
        product.setPrice(dto.getPrice());
        product.setDescription(dto.getDescription());


        Product savedProduct=productRepository.save(product);


        return new ProductResponseDTO(
                savedProduct.getId(),
                savedProduct.getName(),
                savedProduct.getPrice()

        );
    }


//        public Page<ProductResponseDTO> getAllProducts(Pageable pageable){
//                Page<Product> products=productRepository.findAll(pageable);
//                return products.map(product->{
//                    ProductResponseDTO dto=new ProductResponseDTO();
//                    dto.setId(product.getId());
//                    dto.setName(product.getName());
//                    dto.setPrice(product.getPrice());
//                    return dto;
//                });
//        }

    @Override
    public Page<ProductResponseDTO> getAllProducts(int page ,int size){
        Pageable pageable= PageRequest.of(page, size);
        Page<Product> productPage=productRepository.findAll(pageable);
       return productPage.map(product->new ProductResponseDTO(
               product.getId(),
               product.getName(),
               product.getPrice()
       ));
    }





    @Override
   public void deleteById(Long id){
       Product product=productRepository.findById(id)
               .orElseThrow(()->new ProductNotFoundException("Product not found"));

       productRepository.deleteById(id);

    }


    @Override
    public ProductResponseDTO getById(Long id){
        Product product=productRepository.findById(id)
                .orElseThrow(()->new ProductNotFoundException("Product not found"));

        return  new ProductResponseDTO(
                product.getId(),
                product.getName(),
                product.getPrice()
        );
    }

    @Override
    public ProductResponseDTO updateById(Long id,ProductRequestDTO dto){
        Product product=productRepository.findById(id)
                .orElseThrow(()->new ProductNotFoundException("Product not found"));

        product.setName(dto.getName());
        product.setPrice(dto.getPrice());
        product.setDescription(dto.getDescription());

        Product savedProduct=productRepository.save(product);
        return new ProductResponseDTO(
                savedProduct.getId(),
                savedProduct.getName(),
                savedProduct.getPrice()
        );
    }



}
