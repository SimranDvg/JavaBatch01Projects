package CollectionFramwork;

public class OwnGenericClassDemo
{
    public static void main(String[] args) {
        Box<Integer> b = new Box<Integer>();
        b.setData(10);

        Box<Boolean> b1 = new Box<>();
        b1.setData(true);
        Integer i = b.printData();
        System.out.println(i);
        System.out.println(b1.getData());


    }
}
