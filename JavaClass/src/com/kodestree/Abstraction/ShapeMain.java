package com.kodestree.Abstraction;

public class ShapeMain
{
    public static void main(String[] args)
    {
        Shape s = ShapeFactory.createShape("Circle");
        s.draw();
    }
}
