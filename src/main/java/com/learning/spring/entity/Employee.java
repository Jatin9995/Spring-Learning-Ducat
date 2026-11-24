package com.learning.spring.entity;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
// @Scope(value = "prototype") //on every call new bean create
public class Employee {

    private int id;
    private String name, gender;

    // @Autowired // Address ki dependency Employee me inject ki hai @Autowired
    // annotation se
    private EAddress address;

    public Employee() {
        id = 111;
        name = "Jatin";
        gender = "male";
    }

    public Employee(int id, String name, String gender, Address address) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.address = address;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public EAddress getAddress() {
        return address;
    }

    @Autowired // autowiring k through dependency inject kr rahe hai setter
    // parameter me
    public void setAddress(EAddress address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "Employee [id=" + id + ", name=" + name + ", gender=" + gender + ", address=" + address + "]";
    }

}
