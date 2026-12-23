package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ClassPathXmlApplicationContext context =new ClassPathXmlApplicationContext("Bean1.xml","Bean2.xml");
        OrderService order=(OrderService)context.getBean("orderService");
        UserService user=(UserService)context.getBean("userService");
//        OrderService order1=context.getBean(OrderService.class);
//        order.placedOrder();
        System.out.println(user.getNames());
        context.close();
        context.close();

    }
}