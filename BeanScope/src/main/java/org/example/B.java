package org.example;

import org.springframework.stereotype.Component;

@Component
public class B {
    private OrderServise orderservise;
    public B(OrderServise orderservise){
        this.orderservise=orderservise;
    }
}
