package com.kodestree.Typecasting;

import com.kodestree.AbstractDemo.AbstractDemo.Addition;

public class PrimitiveDataCasting
{
    public static void main(String args[])
    {
        int a = 10;
        double d = a;
        System.out.println(d);

        char c = 'A'; //2 bytes
        int i = c; //converting implicitly for 4 byte
        System.out.println(i);

        //Narrowing

        double d2 = 10.67;
        int i2 = (int) d2;
        System.out.println(i2);

        int i3 =130; // 4 byte
        byte b = (byte) i3; // 1 byte -> -128 to 127
        System.out.println(b);
    }
}
