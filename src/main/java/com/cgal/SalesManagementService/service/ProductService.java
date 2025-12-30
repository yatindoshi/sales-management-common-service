package com.cgal.SalesManagementService.service;

import com.cgal.SalesManagementService.domain.entity.Product;
import com.cgal.SalesManagementService.repository.ProductRepository;
import com.cgal.SalesManagementService.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.util.ArrayList;

@Service
@AllArgsConstructor
@Component
@Slf4j
public class ProductService {

    private ProductRepository productRepository;

    private UserRepository userRepository;

    public void processFile(MultipartFile file, String userId) {
        try {
            Workbook workbook = new XSSFWorkbook(file.getInputStream());
            Sheet sheet = workbook.getSheetAt(0);
            var products = new ArrayList<Product>();
            var user= userRepository.findById(userId)
                    .orElseThrow(RuntimeException::new);

            for (Row row : sheet) {
                if (row.getRowNum() == 0) {
                    if (!"Sl.No.".equals(row.getCell(0).getStringCellValue()) ||
                            !"BrandName".equals(row.getCell(1).getStringCellValue()) ||
                            !"ProductCategory".equals(row.getCell(2).getStringCellValue()) ||
                            !"ProductName".equals(row.getCell(3).getStringCellValue()) ||
                            !"SubProductName".equals(row.getCell(4).getStringCellValue()) ||
                            !"Quantity".equals(row.getCell(5).getStringCellValue()) ||
                            !"Price".equals(row.getCell(6).getStringCellValue())) {
                        throw new IllegalArgumentException("Fire format is not proper");
                    }
                    continue;
                }
                products.add(new Product(row.getCell(1).getStringCellValue(),
                        row.getCell(2).getStringCellValue(),
                        row.getCell(3).getStringCellValue(),
                        row.getCell(4).getStringCellValue(),
                        (int)row.getCell(5).getNumericCellValue(),
                        BigDecimal.valueOf(row.getCell(6).getNumericCellValue()),
                        user
                ));

            }
            productRepository.saveAll(products);
        } catch (Exception e) {
            log.error(e.getMessage());
        }
    }
}