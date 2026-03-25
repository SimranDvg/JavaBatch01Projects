package com.kodestree.Abstraction;

public class Triangle implements Shape
{

    @Override
    public void draw() {
        System.out.println("Drawing Triangle");
    }

    @Override
    public void erase() {
        System.out.println("Erasing Rectangle");
    }
}
