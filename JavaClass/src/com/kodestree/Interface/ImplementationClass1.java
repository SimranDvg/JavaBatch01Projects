package com.kodestree.Interface;

public class ImplementationClass1 implements FirstInterface{
    @Override
    public void method() {
        System.out.println("Interface implemented method");
    }

    public void testMethod(){
        System.out.println("class specific method");
    }
}
