//18. Check Leap Year
//Create a class LeapYearChecker with a method isLeapYear to check if a year is a leap year.
//Explanation: Implements logical conditions for leap year calculation.

import java.util.*;
class leap
{ Scanner sc=new Scanner(System.in);
  int num;
void setdata()
{
System.out.print("Enter Value:");
num=sc.nextInt();
}
void isleapYear()
{
if(num%400==0&&num%100!=0||num%4==0)
{
System.out.print("Year Is Leap ");
}
else
{
System.out.print("Year Is Not Leap");
}
}																	
}
class checkYearLeap
{ public static void main(String x[])
  { leap l1=new leap();
    l1.setdata();
    l1.isleapYear();

  }
}