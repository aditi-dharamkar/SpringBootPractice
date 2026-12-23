package org.example;

import java.util.ArrayList;
import java.util.List;

public class UserService {
    List<String> names=new ArrayList<>();
    public UserService( List<String> names){
        System.out.println("UserService created");
        this.names=names;
    }
    public void init(){
        System.out.println("Bean initilization starts");
    }
    public List<String> getNames() {
        System.out.println("Names of user are : ");
        return names;
    }
    public void cleanup(){
        System.out.println("Bean destroyed : ");
    }
}
