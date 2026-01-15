//8. Find Square of a Number
//Create a class SquareFinder with a method square that calculates the square of a number.
//Explanation: Covers single-parameter logic in methods.

import java.util.*;
class SquareFinder
{
Scanner sc=new Scanner(System.in);
 int num;
void setData()
{
System.out.print("Enter Value Of A:");
   num=sc.nextInt();
}
void squareCalulate()
{
  System.out.print("Square Is:"+num*num);
  
}
}
class FindSquare
{ public static void main(String x[])
  { SquareFinder s1=new SquareFinder();
    s1.setData();
    s1.squareCalulate();
    
  }


}