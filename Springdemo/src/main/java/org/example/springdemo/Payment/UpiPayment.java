package org.example.springdemo.Payment;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class UpiPayment implements PaymentService{
    public void pay(){
        System.out.println("Payment by UPI");
    }

}
