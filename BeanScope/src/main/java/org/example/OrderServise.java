package org.example;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")//@Scope("singleton")
public class OrderServise {
    public OrderServise(){
        System.out.println("OrderService created");
    }
    public void placedOrder(){
        System.out.println("Order placed");
    }
}
