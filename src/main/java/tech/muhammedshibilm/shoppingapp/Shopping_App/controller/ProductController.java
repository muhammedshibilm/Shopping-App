package tech.muhammedshibilm.shoppingapp.Shopping_App.controller;

import org.springframework.web.bind.annotation.*;
import tech.muhammedshibilm.shoppingapp.Shopping_App.model.Product;
import tech.muhammedshibilm.shoppingapp.Shopping_App.service.ProductService;

import java.util.List;


@RestController
public class ProductController {

    ProductService service;

    ProductController(ProductService service){
        this.service = service;
    }

    @GetMapping("/products")
    public List<Product> getProducts(){
        return  service.getProducts();
    }

    @GetMapping("/product/{prodId}")
    public Product getProductById(@PathVariable int prodId){
         return  service.getProductById(prodId);
    }

    @PostMapping("/product")
    public  Product addProduct(@RequestBody Product product){
           System.out.println(product);
          service.addProduct(product);
          return  product;
    }

    @PutMapping("/product")
    public  Product updatedProduct(@RequestBody Product product){
        service.updateProoduct(product);
        return  product;
    }

    @DeleteMapping("/product/{prodId}")
    public  void deletedProduct(@PathVariable int prodId){
        service.deleteProduct(prodId);

    }


}
