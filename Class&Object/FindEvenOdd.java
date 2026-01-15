//4. Check Even or Odd
//Create a class NumberChecker with a method isEven that checks if a number is even or odd.
//Explanation: Focuses on using modulus operator in logic.

import java.util.*;
class NumberChecker
{
 void isEven(int a)
 {
  if(a%2==0)
   {
   System.out.print("Even Number");
   }
  else
    {
   System.out.print("odd Number");
   }

 }

}
class FindEvenOdd
{
 public static void main(String x[])
 { Scanner sc=new Scanner(System.in);
   NumberChecker n1 =new NumberChecker();
   System.out.print("Enter Number Is :");
   int a=sc.nextInt();
   n1.isEven(a);
  
 }
}