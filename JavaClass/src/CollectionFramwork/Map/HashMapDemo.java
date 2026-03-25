package CollectionFramwork.Map;

import java.util.*;

public class HashMapDemo
{
    public static void main(String[] args) {
        Map<Integer,String> emp =  new HashMap();
        //Map<String,Long> phoneDetails
        emp.put(1,"John");
        emp.put(2,"Mary");
        emp.put(3,"Jane");
        emp.put(4,"Doe");
        emp.put(5,"James");
        emp.put(6,"James");
        emp.put(6,"Emily"); // replace the old value with new value
        System.out.println(emp); //{1=John, 2=Mary, 3=Jane, 4=Doe, 5=James, 6=Emily}

        // get a value of key
        System.out.println(emp.get(4));

        // to check whether key exist or not
        System.out.println(emp.containsKey(5));
        System.out.println(emp.containsKey(7));

        //to check whether value exist or not
        System.out.println(emp.containsValue("John"));
        System.out.println(emp.containsValue("Joy"));

        System.out.println(emp.size());

        System.out.println(emp.keySet());
        System.out.println(emp.values());
        System.out.println(emp.entrySet());

        Set s = emp.keySet();
        Iterator it = s.iterator();
        while(it.hasNext()) {
            System.out.println(it.next());
        }

        emp.put(7,"diana");
        // remove entry from map
        System.out.println("before deleting one entry "+emp);
        emp.remove(7);
        System.out.println("after deleting one entry "+emp);

        // foreach is used to iterate over the object type
        // using foreach loop we iterated over the keys of map
        for(Integer key : emp.keySet())
        {
            System.out.println(key);
        }

        // using foreach loop we iterated over the values of map

        for(String values : emp.values())
        {
            System.out.println(values);
        }

        // iterating over the entries of the map using foreach

        for(Map.Entry<Integer,String> entry : emp.entrySet())
        {
            System.out.println(entry.getKey()+" "+entry.getValue());
            if(entry.getValue().equals("Emily"))
            {
                entry.setValue("Joy");
            }
        }
        System.out.println("After modifying one entry value emily is changed to Joy "+emp);
    }
}
