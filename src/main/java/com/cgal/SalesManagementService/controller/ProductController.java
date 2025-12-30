package com.cgal.SalesManagementService.controller;

import com.cgal.SalesManagementService.service.ProductService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@AllArgsConstructor
public class ProductController {

    private ProductService productService;

    @PostMapping("products")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public void uploadStock(@RequestParam("file") MultipartFile file, @RequestParam("userId") String userId)  {
        System.out.println("File name: " + file.getOriginalFilename());
        productService.processFile(file, userId);
    }
}
