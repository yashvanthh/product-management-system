package com.dyashin.Product.Management.System.dto;

import lombok.Data;

@Data
public class ProductDTO {

    private String p_name;

    private String p_description;

    private String p_image;
    private Long p_amount;
}
