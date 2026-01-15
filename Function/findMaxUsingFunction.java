//Find Maximum of Two Numbers
//Write a function findMax(int a, int b) that returns the maximum of two numbers.
//Call this function in main() and print the result.

import java.util.*;
class findMaxUsingFunction
{ 
public static void findmax(int a,int b)
{ 
 if(a>b)
  {
  System.out.print("a is Max");
  }else{ 
        System.out.print("b is Max");
       }
}
 public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
   System.out.print("Enter Value Of A:");
   int a=sc.nextInt();
   System.out.print("Enter Value Of B:");
   int b=sc.nextInt();
   findmax(a,b);

  }
} 