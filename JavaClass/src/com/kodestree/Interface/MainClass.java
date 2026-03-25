package com.kodestree.Interface;

public class MainClass
{
    public static void main(String[] args) {
        FirstInterface impl = new ImplementationClass();
        impl.method();
        impl.defaultMethod();

        FirstInterface impl1 = new ImplementationClass1();
        impl1.method();

        if(impl1 instanceof ImplementationClass1) {
            ImplementationClass1 impl2 = (ImplementationClass1) impl1;
            impl2.testMethod();
        }
    }
}
