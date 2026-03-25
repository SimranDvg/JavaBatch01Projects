package com.kodestree.Abstraction;

import com.kodestree.Interface.FirstInterface;
import com.kodestree.Interface.ImplementationClass;

public class Circle implements Shape {
    public void draw() {
        System.out.println("Drawing Circle");
    }

    @Override
    public void erase() {
        System.out.println("Erasing Circle");
    }
}
