package org.example.springdemo;

public class UserService {
    private String name;
    private int age;
    UserService(String name,int age){
        this.name=name;
        this.age=age;
    }
    void display(){
        System.out.println("Name of Customer : "+name);
        System.out.println("Age of the Customer : "+age);
    }
}
