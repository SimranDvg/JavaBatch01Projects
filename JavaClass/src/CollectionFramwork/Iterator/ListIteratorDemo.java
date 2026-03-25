package CollectionFramwork.Iterator;

import java.util.*;

public class ListIteratorDemo {

    public static void main(String[] args) {

        List<String> list = new LinkedList<>();
        list.add("Java");
        list.add("spring");
        list.add("Hibernate");
        list.add("Springboot");

        ListIterator lit = list.listIterator();

        while(lit.hasNext())
        {
            String val = (String) lit.next();
            System.out.println(val);

            if(val.equalsIgnoreCase("Spring"))
            {
                lit.set("React"); //replace
                lit.add("Spring"); // add the element after React
            }
        }
        System.out.println(list);

        //backward traversal

        while(lit.hasPrevious())
        {
            String val = (String) lit.previous();
            System.out.println(val);
        }

        System.out.println(lit.nextIndex());
        System.out.println(lit.previousIndex());
    }
}
