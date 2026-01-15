//6. Find the Maximum of Three Numbers
//Create a class MaxFinder with a method findMax that returns the largest of three numbers.
//Explanation: Enhances problem-solving using conditional statements.

import java.util.*;
class MaxFinder
{
 int findMax(int a,int b,int c)
 {
  if(a>b&&a>c)
   return a;
  else if(b>a&&b>c)
   return b;
   else
   return c;
 
 }

}
class MaximumNumber
{ 
public static void main(String x[])
  {
  MaxFinder f1=new MaxFinder();
  int result=f1.findMax(12,23,53);
  System.out.print(result);
  }
 
}
