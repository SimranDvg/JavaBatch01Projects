package CollectionFramwork;

import java.util.ArrayList;
import java.util.Collections;

public class CollectionsClassDemo
{
    public static void main(String[] args) {
        ArrayList al = new ArrayList();
        al.add(10);
        al.add(7);
        al.add(5);
        al.add(8);
        Collections.reverse(al);
        System.out.println("reverse"+al);
        Collections.sort(al);
        System.out.println("sorted arraylist"+al);
        Collections.shuffle(al);
        System.out.println("shuffle"+al);

        // Generic will ensure that you insert specfic type data inside a collection objects
        // using generic you can convert collection object into homogeneous type
        ArrayList<String> al2 = new ArrayList();
        al2.add("simran");
    }
}
