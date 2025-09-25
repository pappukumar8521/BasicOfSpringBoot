package com.example.productlist;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class ProductlistApplication {

	public static void main(String[] args) {

		ApplicationContext context = SpringApplication.run(ProductlistApplication.class, args);
		Mycomponent myComponent = context.getBean(Mycomponent.class);
		myComponent.getMessage();

		//Mycomponent mycomponent=new Mycomponent();

	}

}