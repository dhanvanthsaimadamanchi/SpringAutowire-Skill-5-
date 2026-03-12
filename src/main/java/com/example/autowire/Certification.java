package com.example.autowire;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Certification {

    @Value("201")
    private int id;

    @Value("AWS")
    private String name;

    @Value("2025")
    private String date;

    public void display() {
        System.out.println(id+" "+name+" "+date);
    }
}