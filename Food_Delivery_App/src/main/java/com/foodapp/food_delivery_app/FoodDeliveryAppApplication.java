package com.foodapp.food_delivery_app;

import com.foodapp.config.AppConfig;
import com.foodapp.bean.DeliveryPartner;
import com.foodapp.bean.Order;
import com.foodapp.bean.Restaurant;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

@SpringBootApplication
public class FoodDeliveryAppApplication {

    public static void main(String[] args) {
        // Load XML context first
        ClassPathXmlApplicationContext xmlContext =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        // Load Java config context and set parent as XML
        AnnotationConfigApplicationContext ctx =
                new AnnotationConfigApplicationContext(AppConfig.class);
        ctx.setParent(xmlContext);

        // Fetch beans
        Order order = ctx.getBean(Order.class);
        Restaurant restaurant = ctx.getBean(Restaurant.class);
        DeliveryPartner partner = ctx.getBean(DeliveryPartner.class);

        // Call methods
        order.showOrderPlaced();
        restaurant.acceptOrder();
        partner.deliverOrder();

        // Close contexts
        ctx.close();
        xmlContext.close();
    }
}