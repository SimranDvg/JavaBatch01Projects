package com.kodestree.Interface;

public class OverridingMain extends Object
{
    public static void main(String[] args)
    {
        Parent obj = new Parent();
        System.out.println("Objects toString() output "+obj.toString());
        obj.getBike();
        obj.trip();

        Parent obj2 =new Child();
        System.out.println("Objects toString() output "+obj2.toString());
        obj2.getBike();
        obj2.trip();

        Child obj3 = (Child)obj2;
        obj3.trip();

        System.out.println("square root "+ Math.sqrt(6));

        Object o1 = new Object();


    }
}
