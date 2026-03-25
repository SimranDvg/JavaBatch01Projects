package ExceptionHandling;

public class Example1
{
    public static void main(String[] args) {
        int x = 8;
        int y = 0;
        String str = null;
        //System.exit(0);
        try {
            System.out.print("inside the try block");
            System.out.println(x / y);
            //System.out.println(str.trim());
        }
        catch (NullPointerException e)
        {
            System.out.println("message of the exception "+e.getClass().getName());
        }
        catch (ArithmeticException e)
        {
            System.out.println("message of the exception "+e.getClass().getName());
            System.out.println(" e.getCause()  "+ e.getStackTrace());
        }
        catch (Exception e)
        {
            System.out.println("message of the exception "+e.getClass().getName());
        }

        // we can write generalized and specialized catch block but specialized should be the first block after that you can write
        //generalized catch block

        int[] arr = new int[3];
        arr[0] = 1;
        arr[1] =2;
        arr[2] =3;
        try {
            arr[3] = 4;
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            System.out.println("message of the exception "+e.getClass().getName());
        }
        finally {
            System.out.println("I am finally block");
        }


        System.out.println("simran");
        System.out.println("kodestree");
    }
}
