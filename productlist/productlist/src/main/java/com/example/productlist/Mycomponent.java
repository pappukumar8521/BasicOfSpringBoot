package com.example.productlist;

import org.springframework.stereotype.Component;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
@Component
public class Mycomponent {
    public Mycomponent() {
        System.out.println("Result from MyComponent");
    }

    public void getMessage() {
        System.out.println("Result from getMessage");
    }
}
