package com.foodapp.bean;

import org.springframework.stereotype.Component;

@Component
public class Restaurant {
    private String name = "Foodie's Paradise";

    public void acceptOrder() {

        System.out.println("Restaurant " + name+ " accepted the order");
    }
}