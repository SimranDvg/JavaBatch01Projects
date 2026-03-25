package CollectionFramwork.Set;

import java.util.Iterator;
import java.util.LinkedHashSet;

public class LinkedHashSetDemo
{
    //features :
    // Maintain insertion order
    //Allow one null
    //duplicates are not allowed
    //slightly faster than HashSet
    //HashTable and LinkedList

    public static void main(String[] args)
    {
        LinkedHashSet hs = new LinkedHashSet();
        hs.add(10);
        hs.add(20);
        hs.add(30);
        hs.add(30);
        hs.add(null);
        hs.add(null);
        System.out.println(hs);
        Iterator i = hs.iterator();
        while(i.hasNext())
        {
            System.out.println(i.next());
            i.remove();
        }
    }
}
