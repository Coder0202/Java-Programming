//11. Reverse a Number
//Create a class NumberReverser with a method reverse that reverses a given integer number.
//Explanation: Covers basic loops for number manipulation.

import java.util.*;
class NumberReverser
{ Scanner sc=new Scanner(System.in);
 int number,r;
 int rev=0;
void setNumber()
{
 System.out.print("Enter Value Of Number:");
 number=sc.nextInt();
}
void reverse()
{ while(number!=0){
 r=number%10;
 rev=rev*10+r;
 number=number/10;
 }
  System.out.print("Reverse"+rev);
}
}
class Reverse
{ public static void main(String x[])
  { NumberReverser n1=new NumberReverser();
    n1.setNumber();
   n1.reverse();
  }
}