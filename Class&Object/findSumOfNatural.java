//20. Calculate Sum of 1 to Nth Natural Numbers
//Create a class NaturalNumberSum with a method calculateSum that computes the sum of the 1 to Nth natural numbers.
//Explanation: Reinforces loops and arithmetic series formula.
import java.util.*;
class nuturalSum
{ Scanner sc=new Scanner(System.in);
int num;
void setdata()
{
System.out.print("Enter Value:");
num=sc.nextInt();
}
int calculateSum()
{
 int sum=0;
 for(int i=1;i<=num;i++)
  {
  sum=sum+i;
  }
return sum;
}
}
class findSumOfNatural
{
 public static void main(String x[])
  {
  nuturalSum n1=new nuturalSum();
  n1.setdata();
  int result=n1.calculateSum();
  System.out.print("Sum of nth Natural Number Is:"+result);
  }
}