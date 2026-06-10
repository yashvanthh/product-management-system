package com.dyashin.Product.Management.System.service.impl;

import com.dyashin.Product.Management.System.dto.ProductDTO;
import com.dyashin.Product.Management.System.entity.Product;
import com.dyashin.Product.Management.System.exception.ResourceNotFoundException;
import com.dyashin.Product.Management.System.repository.ProductRepository;
import com.dyashin.Product.Management.System.service.ProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.UUID;

@RequiredArgsConstructor
@Service
@Slf4j
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;

    @Override
    public Product createProduct(ProductDTO dto) {
        log.info("inside createProduct()");
        Product product = new Product();
        product.setId(UUID.randomUUID());
        product.setP_amount(dto.getP_amount());
        product.setP_name(dto.getP_name());
        product.setP_description(dto.getP_description());
        product.setP_image(dto.getP_image());
        return repository.save(product);


    }

    @Override
    public Product updateProduct(ProductDTO dto, String id) {
        log.info("inside updateProduct()");
        Product product = (Product) repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
        product.setP_name(dto.getP_name());
        product.setP_description(dto.getP_description());
        product.setP_image(dto.getP_image());
        return repository.save(product);
    }


    @Override
    public List<Product> getAllProducts() {
        log.info("inside getAllProducts()");
        return repository.findAll();
    }

    @Override
    public void deleteProduct(String id) {
        log.info("inside deleteProduct()");
        Product product = repository.findById(Long.valueOf(id)).orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
        repository.delete(product);
    }

    @Override
    public Product getProductById(String id) {
        log.info("inside getProductById()");
        return repository.findById(Long.valueOf(id)).orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));

    }

}
