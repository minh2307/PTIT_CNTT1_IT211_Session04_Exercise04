package com.example.b5_ss04_it211.controller;

import com.example.b5_ss04_it211.model.Product;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private List<Product> products = new ArrayList<>();

    @PutMapping("/{productId}")
    public Object updateProduct(@PathVariable String productId,
                                @RequestBody Product updatedProduct) {

        for (Product p : products) {

            if (p.getProductId().equals(productId)) {

                p.setName(updatedProduct.getName());
                p.setPrice(updatedProduct.getPrice());

                return p;
            }
        }

        return "Product not found!";
    }

    // DELETE PRODUCT
    @DeleteMapping("/{productId}")
    public String deleteProduct(@PathVariable String productId) {

        for (Product p : products) {

            if (p.getProductId().equals(productId)) {

                products.remove(p);

                return "Delete product successfully!";
            }
        }

        return "Product not found!";
    }
}
