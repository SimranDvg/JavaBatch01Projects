package com.kodestree;

public class StringExamples
{
    public static void main(String[] args)
    {

        String s1 = "hello";
        s1 = s1.concat("world");
        System.out.println(s1); // helloworld

        // what is the output?

        //3.

        String s = "Hello";
        String s2 = s1.concat("world");
        System.out.println(s); // hello
        System.out.println(s2); // helloworld

        // what is the output?

        String s3 ="Hello";
        String s4 = s1.replace('H','h');
        String s5 = s1.toUpperCase();
        String s6 = s3.toLowerCase();


        StringBuffer sb = new StringBuffer("Hello");
        sb.append("world");
        System.out.println(sb);


    }
}
