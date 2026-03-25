package CollectionFramwork.Set;

import java.util.ArrayList;
import java.util.HashSet;

public class HashSetDemo
{
    public static void main(String[] args) {

        HashSet hs = new HashSet();
        hs.add(10);
        hs.add(45);
        hs.add(10);
        hs.add(30);
        hs.add(null);
        hs.add("tech");
        hs.add(null);
        System.out.println(hs);

        ArrayList al = new ArrayList();
        al.add(10);
        al.add(45);
        al.add(10);
        al.add(30);
        al.add(null);
        al.add(null);
        HashSet hs1 = new HashSet(al);
        System.out.println(hs1);
    }
}
