package com.learning.spring.entity;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component(value = "add2")
@Primary // Use @Primary to give higher preference to a bean when there are multiple
         // beans of the same type.
public class Address2 implements EAddress {

    private String city, state;

    public Address2() {
        city = "ChittranjanPark";
        state = "New Delhi";
    }

    public Address2(String city, String state) {
        this.city = city;
        this.state = state;
        System.out.println("default constructor called");

    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    @Override
    public String toString() {
        return "Address [city=" + city + ", state=" + state + "]";
    }

}
