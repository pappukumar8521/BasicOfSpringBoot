package com.example.productlist;

import org.springframework.stereotype.Component;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
@SpringBootApplication
@Component
public class Mycomponent {
    public Mycomponent(){
        System.out.println("Result form MyComponent");
    }
    public void getGatmessage(){
        System.out.println("Result form getmessage");
    }
}
