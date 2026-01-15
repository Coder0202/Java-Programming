//Q41. Write a Java program to check whether a given number is a Harshad number (i.e., divisible by the sum of its digits) for numbers from 1 to n.
//Explanation: Use a loop to iterate through numbers, then another loop to find sum of digits, then check divisibility.

import java.util.*;
class harshadNumber
{
 public static void main(String x[])
   {
  Scanner sc=new Scanner(System.in);
  int n=sc.nextInt();
  int total=n;
  boolean flag=false;
  int sum=0,r;
  while(n!=0)
      { 
      r=n%10;
      sum=sum+r;
      n=n/10;
   
        }
     if(total%sum==0)
       {
     System.out.print("Harshad Number");
       }
     else
       {
     System.out.print(" Not Harshad Number");
       }
  


   }
}