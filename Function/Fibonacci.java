//Fibonacci Series (n terms)
//Write a function printFibonacci(int n) that prints the first n terms of the Fibonacci series.
//Example: Input 5 → 0 1 1 2 3.

import java.util.*;
class Fibonacci
{ public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
    System.out.print("Enter Value:");
    int b=sc.nextInt();
   findfib(b);
  }
  public static void findfib(int num)
  { int f1=0,f2=1,fib=0;
     System.out.print("\t"+f1+"  "+f2);
  for(int i=0;i<=num;i++)
    { 
      fib=f1+f2;
      System.out.print("  "+fib);
     f1=f2;
     f2=fib;
    }
   }
}