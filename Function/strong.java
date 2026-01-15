

//Write a function to check if a number is a strong number (sum of factorial of digits = number).

import java.util.*;
class strong
{
    static void checkStrong(int n)
    {
        int sum=0;
        int temp=n;
        while(n!=0)
        {
            int r=n%10;
            int f=1;
            for(int i=1;i<=r;i++)
            {
                f=f*i;
            }
            sum=sum+f;
            n=n/10;
        }
        if(sum==temp)
        {
        System.out.println("Strong Number");
        }
        else
        {
         System.out.println("Not Strong Number");    
        }
    }
    public static void main(String x[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number");
        int n=sc.nextInt();
        checkStrong(n);

    }
    
}