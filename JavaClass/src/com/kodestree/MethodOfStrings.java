package com.kodestree;

import java.util.Locale;

public class MethodOfStrings
{
    public static void main(String[] args) {
        String s = "Hello";

        System.out.println(s.length());
        //length() will return length of the String in int

        System.out.println(s.charAt(3));
        // charAt() will return character present at specified index

        char[] ch = s.toCharArray();
        System.out.println(ch);
        System.out.println(ch[0]);
        // toCharArray() method will convert String to Char Array

        //startsWith(String litral)
        System.out.println(s.startsWith("He")); // true

        System.out.println(s.endsWith("e")); //false

        String s1 = "world";
        System.out.println(s.concat(s1)); //Helloworld

        System.out.println(s.toLowerCase());
        //converted to lower case

        System.out.println(s.toUpperCase());
        //converted to upper case

        System.out.println(s.trim());
        // trim() remove white space in begining and ending of the String

        System.out.println(s.substring(3));

        System.out.println(s.substring(0, 3));

        String s2 = "Students_will_join Kodestree Technologies for gaining java knowledge";
        String[] str = s2.split("_");

        for(int i=0;i<str.length;i++)
        {
            System.out.println(str[i]);
        }

        // String has three methods overriden from Object class

        // equals()
        //hashCode();
        // toString();

        // Immutability : Is a behaviour one object is created that object we are trying to modified then new object with new changes will
        // be created created with new changes without effecting the existing object this is known as immutability.
    }
}
