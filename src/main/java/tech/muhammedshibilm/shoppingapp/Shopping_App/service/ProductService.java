package tech.muhammedshibilm.shoppingapp.Shopping_App.service;

import org.springframework.stereotype.Service;
import tech.muhammedshibilm.shoppingapp.Shopping_App.model.Product;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ProductService {

    List<Product> products = new ArrayList<>( Arrays.asList(new Product(1,"apple", 99) , new Product(2,"orange",10), new Product(3,"papaya",22)));
    public List<Product>  getProducts(){
         return  products;
    }

    public  Product getProductById(int prodId){
        return  products.stream().filter(product -> product.getProdId() == prodId ).findFirst().orElse(null);
    }

    public  void addProduct(Product product){
        products.add(product);

    }

    public void updateProoduct(Product product) {
        int index = 0;
        for(int i=0; i < products.size(); i++)
            if (products.get(i).getProdId() == product.getProdId())
                index = i;

        products.set(index, product);

    }

    public  void deleteProduct(int prodId){
        int index = 0;
        for(int i=0; i < products.size(); i++)
            if (products.get(i).getProdId() == prodId)
                index = i;

        products.remove(index);


    }
}
