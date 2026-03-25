package ExceptionHandling;

import java.util.Scanner;

public class CheckedCustomExceptionDemo
{
    public static void main(String[] args)
    {
        try {
            checkAge();
        } catch (InvalidAgeForVotingEXception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void checkAge() throws InvalidAgeForVotingEXception
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your age");
        int age = sc.nextInt();
        if(age<18)
        {
            throw new InvalidAgeForVotingEXception("Not eligiable for voting");
        }
        System.out.println("Eligible for voting");
    }
}
