package com.dyashin.Product.Management.System.service;

import com.dyashin.Product.Management.System.dto.ProductDTO;
import com.dyashin.Product.Management.System.entity.Product;

import java.util.List;

public interface ProductService {

    Product createProduct(ProductDTO dto);

    Product updateProduct(ProductDTO dto,String id);

    List<Product> getAllProducts();

    void deleteProduct(String id);

    Product getProductById(String id);

}
