package CollectionFramwork.Sorting.Comparator;

import java.util.ArrayList;
import java.util.Collections;

public class SortingExample
{
    public static void main(String[] args) {
        ArrayList<Employee> empList = new ArrayList<Employee>();
        empList.add(new Employee(101,"John",10000.00,"HR"));
        empList.add(new Employee(103,"David",2000000.00,"Software Engineer"));
        empList.add(new Employee(102,"Scott",150000.00,"Finance"));//this
        empList.add(new Employee(104,"Rafael",5000.00,"Clerk"));

        System.out.println("Based on ID");
        Collections.sort(empList,new SortByEmployeeID());
        System.out.println(empList);

        System.out.println("Based on Name");
        Collections.sort(empList,new SortByEmployeeName());
        System.out.println(empList);

    }
}
