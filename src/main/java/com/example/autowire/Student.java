package com.example.autowire;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {

    @Value("101")
    private int id;

    @Value("Sai")
    private String name;

    @Value("Male")
    private String gender;

    @Autowired
    private Certification certification;

    public void display() {
        System.out.println(id+" "+name+" "+gender);
        certification.display();
    }
}