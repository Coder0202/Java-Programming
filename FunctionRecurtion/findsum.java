//Write a program to find the sum of first n natural numbers using recursion

import java.util.*;
class SumofNatural
{
static int sum(int num)
 {
  if(num==1)
  {
  return 1; 
  }
 else
  {
  return num+sum(num-1);
  }
 }
}
class findsum
{
 public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
    System.out.print("Enter Value of Num:");
    int num=sc.nextInt();
    System.out.print(SumofNatural.sum(num));
  
  }
}