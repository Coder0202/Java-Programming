//Write a function to count the number of digits in a given number.
import java.util.*;
class count
{
    static void digit(int n)
    {
        int count=0;
        while(n!=0)
        {
            count++;
            n=n/10;
        }
        System.out.print("Count Of Digits Is:"+count);
    }
    public static void main(String x[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Number Is:");
        int n=sc.nextInt();
        digit(n);
    }
}