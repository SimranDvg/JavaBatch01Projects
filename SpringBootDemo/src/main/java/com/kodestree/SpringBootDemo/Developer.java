package com.kodestree.SpringBootDemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Developer
{
    @Autowired
    private Laptop laptop;

//    //constructor injection ->In springboot becuase default dependency injection
//    public Developer(Laptop laptop)
//    {
//        this.laptop = laptop;
//    }

    //Setter-Injection
//    @Autowired
//    public void setLaptop(Laptop laptop)
//    {
//        this.laptop = laptop;
//    }

    public void build()
    {
        laptop.compile();
        System.out.println("building Project using laptop");
    }
}
