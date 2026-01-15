//Write a function to print the factors of a number.      
import java.util.*;
class factors
{
    public static void fact(int n)
    {
        for(int i=1;i<=n;i++)
        {
            if(n%i==0)
            {
                System.out.println(i);
            }

        }
    }
    public static void main(String x[])
    { 
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number:");
        int n=sc.nextInt();
        fact(n);
    }
}