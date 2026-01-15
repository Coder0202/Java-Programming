//15. Swap Two Numbers
//Create a class Swapper with a method swap that swaps the values of two numbers without using a third variable.
//Explanation: Covers mathematical operations for swapping.

import java.util.*;
class Swapper
{ Scanner sc=new Scanner(System.in);
  int num1;
  int num2;
 void setData()
 {
  System.out.print("Enter Value Of Num1:");
  num1=sc.nextInt();
  System.out.print("Enter Value Of Num2:");
  num2=sc.nextInt();
 }
  void swap()
 {
 System.out.println("Before Swap Value Of Num1:"+num1);
 System.out.println("Before Swap Value Of Num2:"+num2);
 int temp=num1;
 num1=num2;
 num2=temp;
 System.out.println("After Swap Value Of Num1:"+num1);
 System.out.println("After Swap Value Of Num2:"+num2);

 }
}
class swapNumber
{ public static void main(String x[])
  {  Swapper s1=new Swapper();
     s1.setData();
     s1.swap();
  
  }
}