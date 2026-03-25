package com.kodestree.Abstraction;

public class ShapeFactory
{
    public static Shape createShape(String shapeType){
        if(shapeType.equals("Rectangle")){
            return new Rectangle();
        }
        else if(shapeType.equals("Circle")){
            return new Circle();
        }
        else if(shapeType.equals("Triangle")){
            return new Triangle();
        }
        else
        {
            System.out.println("Invalid Shape");
            return null;
        }
    }
}
