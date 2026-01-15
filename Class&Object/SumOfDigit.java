//17. Calculate Sum of Digits
//Create a class DigitSumCalculator with a method calculateSum that computes the sum of digits of a number.
//Explanation: Practices loops for digit extraction.

import java.util.*;
class sumDigit
{ Scanner sc=new Scanner(System.in);
int num;
void setdata()
{
System.out.print("Enter Value:");
num=sc.nextInt();
}
void calculateSum()
{ int sum=0;
while(num!=0)
{
int r=num%10;
sum=sum+r;
num=num/10;
}
System.out.print("Sum Of Digit Is:"+sum);
}
}
class SumOfDigit
{ public static void main(String x[])
  { sumDigit s1=new sumDigit();
    s1.setdata();
    s1.calculateSum();
  
  }
}
