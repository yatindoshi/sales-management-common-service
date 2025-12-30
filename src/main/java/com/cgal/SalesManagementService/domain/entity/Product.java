package com.cgal.SalesManagementService.domain.entity;

import com.cgal.SalesManagementService.domain.dto.ProductDto;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Entity
@NoArgsConstructor
@Data
public class Product {

    @Id
    private String productId;

    @ManyToMany
    @JoinTable(
            name = "user_prod",
            joinColumns = @JoinColumn(name = "product_id"),
            inverseJoinColumns = @JoinColumn(name = "guid")     )
    private Set<User> users = new HashSet<>();

    private String brand;

    private String productCategory;

    private String productName;

    private String subProductName;

    private BigDecimal price;

    private Integer quantity;

    public Product(String brand, String productCategory, String productName, String subProductName,  Integer quantity, BigDecimal price,User user) {
        this.brand = brand;
        this.productCategory = productCategory;
        this.productName = productName;
        this.subProductName = subProductName;
        this.quantity = quantity;
        this.price = price;
        this.productId = "" + brand.charAt(0) + productCategory.charAt(0) + productName.charAt(0) + subProductName;
        this.users.add(user);
    }

    public Product(ProductDto productDto, User user) {
        brand = productDto.getBrand();
        productCategory = productDto.getProductCategory();
        productName = productDto.getProductName();
        subProductName = productDto.getSubProductName();
        price = productDto.getPrice();
        quantity = productDto.getQuantity();
        productId = "" + brand.charAt(0) + productCategory.charAt(0) + productName.charAt(0) + subProductName;
        users.add(user);
    }
}
