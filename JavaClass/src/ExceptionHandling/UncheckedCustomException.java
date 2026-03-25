package ExceptionHandling;

import java.util.Scanner;

public class UncheckedCustomException
{
    public static void checkSalary()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Salary");
        int salary = sc.nextInt();
        if(salary<0)
        {
            throw new InvalidSalaryException("Salary cann't be lower than -ve");
        }
        System.out.println("Salary is "+salary);

    }

    public static void main(String[] args) {
        try {
            checkSalary();
        }
        catch (InvalidSalaryException e)
        {
            System.out.println(e.getMessage());
        }
        System.out.println("end of main");
    }
}
