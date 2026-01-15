//Q40. Write a java program to find all prime factors of a number.

import java.util.*;
class primeFactor
{
public static void main(String x[])
     {
  Scanner sc=new Scanner(System.in);
  System.out.print("Enter a Number:");
  int num=sc.nextInt();
  int i=2;
      while(i<=num)
         {
             while(num%i==0)
                 {
              num=num/i;
            System.out.println("Prime Factors Of Number Is:"+i);
                 
                 }


       i++;
         }

     }
}