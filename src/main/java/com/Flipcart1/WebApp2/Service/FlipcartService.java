package com.Flipcart1.WebApp2.Service;

import com.Flipcart1.WebApp2.DTO.Product;
import com.Flipcart1.WebApp2.Entity.ProductEntity;
import com.Flipcart1.WebApp2.Repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FlipcartService {

    @Autowired
    private ProductRepo productRepo;



    public String addProduct(Product product){
        ProductEntity productEntity = new ProductEntity();
        productEntity.setProductId(product.getProductId());
        productEntity.setProductName(product.getProductName());
        productEntity.setPrice(product.getPrice());
        productRepo.save(productEntity);
        return "Product added: " + product.getProductName();
    }
}
