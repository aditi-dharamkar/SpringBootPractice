package org.example.circulardependencydemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderService {

    @Autowired
    private PaymentService paymentservice;

    public void PlacedOrder(){
        paymentservice.pay();
        System.out.println("Order placed");
        orderDetails();
    }
    public void orderDetails(){
        System.out.println("Order Details");
    }
}
