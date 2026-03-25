package ExceptionHandling;

public class ThrowExample
{
    public static void main(String[] args) {

        //example of using throw inside block
        try
        {
            throw new ArithmeticException("Arithmetic Exception occured");
        }
        catch(ArithmeticException e)
        {
            System.out.println(e.getMessage());
        }

        // Example of using throw inside a method
        int age = -15;

        if(age<0)
        {
            throw new IllegalStateException("Age cann't be lower than -ve");
        }
        System.out.println("eligible for vote");
    }
}
