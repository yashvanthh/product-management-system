package com.dyashin.Product.Management.System.controller;

import com.dyashin.Product.Management.System.dto.ApiResponse;
import com.dyashin.Product.Management.System.dto.ProductDTO;
import com.dyashin.Product.Management.System.entity.Product;
import com.dyashin.Product.Management.System.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/products")
@RequiredArgsConstructor

@CrossOrigin("http://localhost:5173/")
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public ResponseEntity<ApiResponse<Product>> createProduct(@RequestBody ProductDTO dto) {
        Product product = productService.createProduct(dto);
        ApiResponse<Product> response = new ApiResponse<Product>(false, product, "Product created successfully");
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Product>> updateProduct(@RequestBody ProductDTO dto, @PathVariable String id) {
        Product product = productService.updateProduct(dto, id);
        ApiResponse<Product> response = new ApiResponse<>(false, product, "Product updated successfully");
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Product>>> getAllProducts() {
        List<Product> allProducts = productService.getAllProducts();
        ApiResponse<List<Product>> response = new ApiResponse<>(false, allProducts, "Products fetched successfully");
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Product>> getProductById(@PathVariable String id) {
        Product product = productService.getProductById(id);
        ApiResponse<Product> response = new ApiResponse<>(false, product, "Product fetched successfully");
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteProduct(@PathVariable String id) {
        productService.deleteProduct(id);
        ApiResponse<Void> response = new ApiResponse<>(false, null, "Product deleted successfully");
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}