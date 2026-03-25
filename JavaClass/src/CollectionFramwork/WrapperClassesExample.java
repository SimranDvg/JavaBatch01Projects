package CollectionFramwork;

public class WrapperClassesExample
{
    public static void main(String[] args) {

        //Auto boxing
        int num = 5;
        Integer obj = num;

        System.out.println("obj.getClass() = " + obj.getClass());

        //using wrapper class utility methods
        Integer y = Integer.valueOf(num);
        System.out.println("y.getClass() = " + y.getClass());

        //Auto unboxing , object -> primitive
        int b = obj;
        System.out.println(b);
        // using utility method

        int z = y.intValue();
        System.out.println("z = " + z);

    }


}
