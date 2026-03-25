package com.kodestree;

public class Developer
{
    public Laptop laptop;

    public Developer()
    {
        System.out.println("Developer Constructor");
    }
    public Laptop getLaptop() {
        return laptop;
    }
    //setter-injection
    public void setLaptop(Laptop laptop) {
        this.laptop = laptop;
    }
    //constructor Injection
//    public Developer(Laptop laptop)
//    {
//        this.laptop = laptop;
//    }





    public void build()
    {
        laptop.compile();
        System.out.println( "Developer is building the project" );
    }
}
