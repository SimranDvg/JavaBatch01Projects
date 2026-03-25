package CollectionFramwork.LinkedList;

import java.util.LinkedList;

public class LinkedListExample
{
    public static void main(String[] args) {
        LinkedList l1 = new LinkedList();
        l1.add("A");
        l1.add("1");
        l1.add("2");
        l1.add("3");
        l1.add("B");
        l1.add('C');
        l1.add(null);
        System.out.println( "before using addFirst method "+l1);//

        l1.addFirst("B");
        System.out.println( "After using addFirst method "+l1);

        l1.addLast("D");
        System.out.println( "After using addLast method "+l1);

        l1.removeLast();
        l1.removeFirst();
        System.out.println( "After using removeFirst method "+l1);

        System.out.println( "Get"+l1.getFirst());
        System.out.println( "Get"+l1.getLast());

        for(int i=0;i<l1.size();i++)
        {
            if(i%2==0)
            {
                System.out.println(l1.get(i));
            }
        }

        LinkedList l2 = new LinkedList(l1);
        l2.add("A");
        l2.add("1");
        System.out.println( "before using addAll method "+l2);



    }
}
