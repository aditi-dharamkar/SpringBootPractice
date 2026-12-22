package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //metadata of the AppConfig class is given to the context obj
        ConfigurableApplicationContext context =new AnnotationConfigApplicationContext(AppConfig.class);
        //8. Bean is read to use

        context.close();// 10. Bean is destroyed
    }
}