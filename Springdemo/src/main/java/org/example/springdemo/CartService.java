package org.example.springdemo;

import org.springframework.stereotype.Component;

@Component
public class CartService {
    public void cart(){
        System.out.println("Added to Cart ");
    }
}
