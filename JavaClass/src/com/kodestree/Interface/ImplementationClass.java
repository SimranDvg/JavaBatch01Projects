package com.kodestree.Interface;

import com.kodestree.ClassTypeCasting.A;

public class ImplementationClass  implements ChildInterface
{
    public void method()
    {
       System.out.println("method implementation ");
       System.out.println("static member access from the interface "+FirstInterface.num);
       //FirstInterface.num = 50; ,since variables by default static and final
    }

    public void methodB()
    {
        System.out.println("method implementation ");
    }

    @Override
    public void methodChildInterface() {

    }
}
