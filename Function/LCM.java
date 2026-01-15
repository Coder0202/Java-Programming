//Write a function to find the LCM of two numbers using HCF.
import java.util.*;
class LCM
{
    static int hcf(int a,int b)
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
        return a;
    }
    static int lcm(int a,int b)
    {
        return (a*b)/hcf(a,b);
    }
    public static void main(String x[])
    { Scanner sc=new Scanner(System.in);
    System.out.println("Enter two numbers:");
    int a=sc.nextInt();
    int b= sc.nextInt();
    System.out.println("Lcm is:"+lcm(a,b)); 
    }


}