//12. Find Factorial of a Number
//Create a class FactorialCalculator with a method findFactorial to compute the factorial of a number.
//Explanation: Focuses on iterative or recursive logic.

import java.util.*;
class FactorialCalculator
{
 void findFactorial(int number)
{ int f=1;
 for(int i=1;i<=number;i++)
 {
  f=f*i;
 }
 System.out.print("Factorial Is:"+f);
}
}
class Factorial
{ public static void main(String x[])
  { FactorialCalculator f1=new FactorialCalculator();
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter Value Of A:");
    int a=sc.nextInt();
    f1.findFactorial(a);
   
  }

}