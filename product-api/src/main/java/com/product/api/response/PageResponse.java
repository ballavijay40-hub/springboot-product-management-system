package com.product.api.response;

import com.product.api.dto.ProductResponseDTO;

import lombok.AllArgsConstructor;
import lombok.Getter;


import java.util.List;

@Getter
@AllArgsConstructor
public class PageResponse<T> {
    private List<ProductResponseDTO> data;
    private int currentPage;
    private int totalPages;
    private long totalItems;


}
