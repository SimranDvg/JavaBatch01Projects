package ExceptionHandling;

public class ExceptionPropagation
{
    public static void main(String[] args)
    {
        method2();
    }

    public static void method1()
    {
//        try
//        {
//            method3();
//        }
//        catch(Exception e)
//        {
//            System.out.println(e);
//        }
        method3();
    }

    public static void method2()
    {
        method1();
    }

    public static void method3()
    {
        int x = 4;
        int y = 0;

        //try
        //{
            System.out.println(x/y);
        //}
//        catch(ArithmeticException e)
//        {
//            System.out.println(e.getMessage());
//        }
    }
}

