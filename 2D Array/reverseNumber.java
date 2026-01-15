//Reverse a Number
//Write a function reverseNumber(int n) that returns the reverse of a given number.
//Example: Input 456 → Output: 654.
import java.util.*;
class reverseNumber
{ public static void main(String x[])
  {
  findRevese(123.0);
  }
 public static void findRevese(int num,int m)
 {
 while(num!=0)
   {
   int r=num%10;
   m=r*10+m;
   num=num/10;
   }
 System.out.print(m);
 }
}
