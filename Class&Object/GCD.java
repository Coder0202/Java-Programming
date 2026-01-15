//19. Find GCD of Two Numbers
//Create a class GCDCalculator with a method findGCD to compute the greatest common divisor of two numbers.
//Explanation: Introduces loops and mathematical relationships.

import java.util.*;
class GCDCalculator
{ Scanner sc=new Scanner(System.in);
int a,b;
void setdata()
{
System.out.print("Enter Value:");
a=sc.nextInt();
System.out.print("Enter Value:");
b=sc.nextInt();
}
void findGCD()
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
}
class GCD
{ public static void main(String x[])
  { GCDCalculator g1=new GCDCalculator();
    g1.setdata();
    g1.findGCD();
     
  }
}