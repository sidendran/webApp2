package com.Flipcart1.WebApp2.Controller;

import com.Flipcart1.WebApp2.DTO.Product;
import com.Flipcart1.WebApp2.Service.FlipcartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/flipcart")
public class FlipcartController {

    @Autowired
    private FlipcartService flipcartService;

    @PostMapping("/addProduct")
    public String addProduct(@RequestBody Product product){
        return flipcartService.addProduct(product);
    }
}
