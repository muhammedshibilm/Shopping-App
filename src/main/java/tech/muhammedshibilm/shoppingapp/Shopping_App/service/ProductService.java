package tech.muhammedshibilm.shoppingapp.Shopping_App.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tech.muhammedshibilm.shoppingapp.Shopping_App.model.Product;
import tech.muhammedshibilm.shoppingapp.Shopping_App.repository.ProductRepo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    ProductRepo  repo;

    public List<Product>  getProducts(){
         return  repo.findAll();
    }

    public  Product getProductById(int prodId) {
        return  repo.findById(prodId).orElse(new Product());
    }

    public  void addProduct(Product product){
        repo.save(product);

    }

    public void updateProduct(Product product) {
        repo.save(product);
    }

    public  void deleteProduct(int prodId){
        repo.deleteById(prodId);
    }
}
