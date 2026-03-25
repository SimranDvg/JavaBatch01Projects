package CollectionFramwork.Set;

import java.util.TreeSet;

public class TreeSetDemo
{
    public static void main(String[] args) {
        TreeSet<Integer> ts = new TreeSet();
        ts.add(1);
        ts.add(30);
        ts.add(20);
        ts.add(40);
        ts.add(2);
        ts.add(5);
        System.out.println(ts);
        System.out.println(ts.first());
        System.out.println(ts.last());
        System.out.println(ts.headSet(5));
        System.out.println(ts.tailSet(30));
        System.out.println(ts.subSet(5, 30));
    }
}
