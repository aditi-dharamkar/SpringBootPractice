package org.example;

import org.springframework.stereotype.Component;

@Component
public class A {
    private OrderServise orderservise;
    public A(OrderServise orderservise){
        this.orderservise=orderservise;
    }
}
