package ExceptionHandling;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.SQLException;

public class CheckedExceptionPropagation
{
    public static void main(String[] args) throws IOException{
        method1();
    }

    public static void method1() throws IOException
    {
        method2();
    }

    public static void method2() throws IOException
    {
        FileInputStream fis = new FileInputStream("abc.txt");
        System.out.println("file opened");
    }
}
