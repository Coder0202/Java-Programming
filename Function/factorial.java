//Write a function to calculate the factorial of a number

import java.util.Scanner;

class factorial{
    public static void fact(int n)
    {   int f=1;
        for(int i=1;i<=n;i++)
        {
            f=f*i;
    }
    System.out.println(f);
}
    public static void main(String x[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number:");
        int num=sc.nextInt();
       fact(num);
    }
}