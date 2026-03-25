package com.kodestree.Abstraction;

public class Rectangle implements Shape
{

    @Override
    public void draw() {
        System.out.println("Drawing Rectangle");
    }

    @Override
    public void erase() {
        System.out.println("Erasing Rectangle");
    }
}
