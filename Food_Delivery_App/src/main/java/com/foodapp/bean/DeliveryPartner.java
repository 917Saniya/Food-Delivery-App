package com.foodapp.bean;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class DeliveryPartner {

    private final String partnerName;

    public DeliveryPartner(@Value("${partner.name:SpeedyExpress}") String partnerName) {
        this.partnerName = partnerName;
    }

    public void deliverOrder() {
        System.out.println("Delivery partner " + partnerName + " is delivering");
    }
}