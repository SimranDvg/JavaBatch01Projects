package CollectionFramwork.Sorting.Comparable;

public class Employee implements Comparable<Employee>
{
    int empId;
    String empName;
    double empSalary;
    String deptName;
    public Employee(int empId, String empName, double empSalary, String deptName)
    {
        this.empId = empId;
        this.empName = empName;
        this.empSalary = empSalary;
        this.deptName = deptName;
    }

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public double getEmpSalary() {
        return empSalary;
    }

    public void setEmpSalary(double empSalary) {
        this.empSalary = empSalary;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "empId=" + empId +
                ", empName='" + empName + '\'' +
                ", empSalary=" + empSalary +
                ", deptName='" + deptName + '\'' +
                '}';
    }

    @Override
    public int compareTo(Employee o) {
       //return o.empId - this.empId;
        return (int)(this.empSalary-o.empSalary);
    }
}
