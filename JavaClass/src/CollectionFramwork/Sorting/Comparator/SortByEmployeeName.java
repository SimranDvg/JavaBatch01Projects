package CollectionFramwork.Sorting.Comparator;

import java.util.Comparator;

public class SortByEmployeeName implements Comparator<Employee> {
    @Override
    public int compare(Employee o1, Employee o2) {
        return o1.empName.compareTo(o2.empName);
    }
}
