package tech.muhammedshibilm.shoppingapp.Shopping_App.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tech.muhammedshibilm.shoppingapp.Shopping_App.model.Product;

@Repository
public interface ProductRepo extends JpaRepository<Product, Integer> {
}
