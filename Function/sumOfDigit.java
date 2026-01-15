//Sum of Digits
//Write a function sumOfDigits(int n) that calculates and returns the sum of digits of a given number.
//Example: Input 123 → Output: 6.

import java.util.*;
class sumOfDigit
{ public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
   System.out.print("Enter Value:");
   int b=sc.nextInt();
   int r=FindSum(b,0);
   System.out.print("Sum of Digit Is:"+r);
  }
  public static int FindSum(int num,int sum)
  {
   while(num!=0)
     {
      int r=num%10;
      sum=sum+r;
      num=num/10;
     }
     return sum;
      
  }
}