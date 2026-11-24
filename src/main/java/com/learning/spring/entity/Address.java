package com.learning.spring.entity;

import org.springframework.stereotype.Component;

@Component(value = "add1")
public class Address implements EAddress {

    private String city, state;

    public Address() {
        city = "Noida";
        state = "UP";
    }

    public Address(String city, String state) {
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
