package org.example.springdemo;


import org.example.springdemo.Payment.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
//@Autowired
public class OrderService {
    private PaymentService paymentservice;
    OrderService(PaymentService paymentservice){
       this.paymentservice=paymentservice;
    }
    public void PlacedOrder(){
        paymentservice.pay();
        System.out.println("Oder Placed");
    }

}
