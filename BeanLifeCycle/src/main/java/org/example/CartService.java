package org.example;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.stereotype.Component;

//3. After finding @component creates bean defination of that class(name,scope,dependency etc)
@Component
public class CartService implements BeanNameAware {//6.Aware interfaces are called
    //4. Instantiate object (object creation)
    public CartService(){
        System.out.println("Cart service constructor...");
    }
    //5. Inject dependencies.
    private String name;


    @Override
    public void setBeanName(String name){
        this.name=name;
        System.out.println("Aware interface method");
    }
    public void addToCart(){
        System.out.println("Item is added in the cart");
    }
    //7. initialization callbacks
    @PostConstruct
    public void start(){
        System.out.println(" bean is initializing");
    }
    //9. destruction callbacks
    @PreDestroy
    public void stop(){
        System.out.println("Bean is destroying");
    }
}
