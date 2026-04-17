package tech.muhammedshibilm.shoppingapp.Shopping_App.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data  // It's for getter and setters
@AllArgsConstructor //It's  used for creating a constructors with name based
@NoArgsConstructor  //It's  used for creating a empty constuctor for getname etc getter and setter use
public class Product {
    private  int prodId;
    private  String prodName;
    private  int price;

}
