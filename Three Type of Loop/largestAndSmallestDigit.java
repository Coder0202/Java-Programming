//Q43. Write a Java program to find the largest and smallest digit of a given number.
// Explanation:
// Use a while loop to extract digits, compare each digit to track max and min.

import java.util.*;
class largestAndSmallestDigit
{
 public static void main(String x[])
  {
  Scanner sc=new Scanner(System.in);
  int small=9,large=0;
  System.out.print("Enter A Number:");
  int num=sc.nextInt();
  while(num!=0)
       {
  
      int digit=num%10;
      if(digit>large)
          { 
          large=digit;
          }
      if(digit<small)
          {
          small=digit;
          }

         num=num/10;
      
       }
   System.out.println("smallest Number:"+small);
      System.out.println("largest Number:"+large);

     }
}
