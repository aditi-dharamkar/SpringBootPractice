package org.example.springdemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class SpringdemoApplication {
    public static void main(String args[]){
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        CartService cartservice=context.getBean(CartService.class);
        cartservice.cart();
        OrderService order=context.getBean(OrderService.class);
        order.PlacedOrder();
    }



}
