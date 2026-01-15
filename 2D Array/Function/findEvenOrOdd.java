//Check Even or Odd
//Write a function isEven(int n) that returns true if the number is even, otherwise false.
//Test the function with user input.

import java.util.*;
class findEvenOrOdd
{ public static void main(String x[])
  { Scanner sc=new Scanner(System.in); 
   System.out.print("Enter Value Of A:");
   int a=sc.nextInt();
   FindEvenOdd(a);
  }
 public static void FindEvenOdd(int a)
  {
   if(a%2==0)
    {System.out.print("Even");}
    else
    {System.out.print("odd");}
   
  }
 }