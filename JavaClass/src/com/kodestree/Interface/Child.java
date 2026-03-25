package com.kodestree.Interface;

public class Child extends Parent
{
    @Override
    public String getBike()
    {
        System.out.println("KTM");
        return null;
    }

    public static void trip()
    {
        System.out.println("Goa"); //Method hiding
    }
}

//Overriding : changing parent class implementation in sub class is known as Overriding
//Is- a relationship is mandatory(Inheritance)
//while overriding you have to maintain same signature
