package com.cgal.SalesManagementService.domain.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
public class ProductDto {

    private String productId = "";

    private String brand;

    private String productCategory;

    private String productName;

    private String subProductName;

    private BigDecimal price;

    private Integer quantity;
}
