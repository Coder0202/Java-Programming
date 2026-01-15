//Write a function to find the sum of first n natural numbers.
import java.util.*;
class natural
{
    static void findsum(int n)
    {
        int sum=0;
        for(int i=1;i<=n;i++)
        {
            sum=sum+i;
        }
        System.out.println("Sum of Natural Numbers Is:"+sum);
    }
    public static void main(String x[])
    { Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        findsum(n);
    }
}