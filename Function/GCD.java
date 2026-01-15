//Write a function to find the GCD (HCF) of two numbers.

import java.util.Scanner;

class GCD{
    static void gcd(int a,int b)
    {
        while(a!=b)
        {
            if(a>b)
            {
                a=a-b;
            }
            else
            {
                b=b-a;
            }
        }
         System.out.println("GCD IS:"+a);
    }
    public static void main(String x[])
    { Scanner sc=new Scanner(System.in);
        System.out.println("Enter Two Numbers:");
        int a=sc.nextInt();
        int b=sc.nextInt();
        gcd(a,b);
    }
}