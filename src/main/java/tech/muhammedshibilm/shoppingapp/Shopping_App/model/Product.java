package tech.muhammedshibilm.shoppingapp.Shopping_App.model;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data  // It's for getter and setters
@AllArgsConstructor //It's  used for creating a constructors with name based
@NoArgsConstructor  //It's  used for creating a empty constuctor for getname etc getter and setter use
public class Product {

    @Id
    private  int prodId;
    private  String prodName;
    private  int price;

}
