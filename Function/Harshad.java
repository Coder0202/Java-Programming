//Write a function to check whether a number is a Harshad number (divisible by sum of its digits)

import java.util.Scanner;

class Harshad
{
    static void checkHarshad(int n)
    {
        int sum=0,temp=n;
        while(temp!=0)
        {
            sum=sum+temp%10;
            temp=temp/10;
        }
        if(n%sum==0)
        System.out.println("Harshad Number");
        else
        System.out.println("Not a Harshad Number");
    }
    public static void main(String x[])
    { 
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a Number:");
        int n= sc.nextInt();
        checkHarshad(n);
    }
}