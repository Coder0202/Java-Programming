//13. Find Power of a Number
//Create a class PowerCalculator with a method power that calculates base raised to an exponent.
//Explanation: Demonstrates looping or recursion.
import java.util.*;

class Calculator
{
void power(int pow,int index)
 {
 int p=1;
 for(int i=1;i<=index;i++)
   {
    p=p*pow;
   }
  System.out.print("Power Is:"+p);
 }
}
class findPower
{ public static void main(String x[])
  {
  Calculator c1=new Calculator();
  Scanner sc = new Scanner(System.in);
  System.out.print("Enter Value of Base:");
  int a=sc.nextInt();
  System.out.print("Enter Value of Power:");
  int b=sc.nextInt();
  c1.power(a,b);
  }
}