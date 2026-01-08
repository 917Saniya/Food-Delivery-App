package com.foodapp.foodapp;

import com.foodapp.config.AppConfig;
import com.foodapp.controller.OrderController;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class FoodAppApplication {

    public static void main(String[] args){
            ApplicationContext ctx =
                    new AnnotationConfigApplicationContext(AppConfig.class);

            OrderController controller = ctx.getBean(OrderController.class);
            controller.placeOrder();
        }
    }

