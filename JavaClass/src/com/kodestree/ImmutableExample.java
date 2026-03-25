package com.kodestree;

import java.util.Date;

public class ImmutableExample
{
    public static void main(String[] args) {
        Date d = new Date();
        Employee emp1 = null;
        d.setYear(2019);
        emp1.getEmpName();
        emp1.getEmpId();
        System.out.println(emp1.toString());
    }
}
