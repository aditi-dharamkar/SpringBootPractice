package org.example.circulardependencydemo;

import org.springframework.stereotype.Component;

@Component
public class PaymentService {

    private OrderService orderservice;
    public void pay(){
        System.out.println(" Payment done");
    }
}
