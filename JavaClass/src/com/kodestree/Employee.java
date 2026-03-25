package com.kodestree;

// declare a class as final
// write a variable which should be private and final
// create a constructor which receives all the variable as arguments and intialize them while creation of the object
//we are providing getters to get the values, we are not providing setter to restrict the modification of final and private
// variable from outside the class.
// if you are using mutable class inside immutable class then every you have to use or return new defencive copy.

//defensive copy : creating a new copy of mutable object instead using or returning the original reference.


import java.util.Date;

public final class Employee
{
    private final String empName;
    private final int empId;
    private final Date joinDate;

    public Employee(String Empname, int EmpId, Date joinDate)
    {
        this.empName = Empname;
        this.empId = EmpId;
        // Defensive copy
        //this.joinDate = joinDate;
        this.joinDate = new Date(joinDate.getTime());
    }

    public String getEmpName()
    {
        return this.empName;
    }
    public int getEmpId()
    {
        return this.empId;
    }

    public Date getJoinDate() {
        return new Date(joinDate.getTime());
        //return joinDate;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "empName='" + empName + '\'' +
                ", empId=" + empId +
                ", joinDate=" + joinDate +
                '}';
    }
}
