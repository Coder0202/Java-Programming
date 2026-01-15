//Calculate Factorial
//Write a function factorial(int n) that returns the factorial of a given number.
//Call it from main() and display the factorial.

import java.util.*;
class factorialUsingFuction
{ public static int findfacto(int num ,int f) 
  { 
   for(int i=1;i<=num;i++)
      {
      f=f*i;
      }
    return f;
     
   
  }
  public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
   System.out.print("Enter Value Of A:");
   int a=sc.nextInt();   
  int r=findfacto(a,1);
  System.out.print(r);
  }
}