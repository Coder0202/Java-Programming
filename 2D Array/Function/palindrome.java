//Palindrome Check (Number or String)
//Write a function isPalindrome(int n) that checks whether a number is palindrome or not.
//Example: Input 121 → true.

import java.util.*;
class palindrome
{ public static void main(String x[])
  {Scanner sc=new Scanner(System.in);
   int a=sc.nextInt();
  palind(a);
  }
  public static void palind(int num)
  {int rev=0;
   int temp=num;
   while(num!=0)
   {
   int r=num%10;
   rev=rev*10+r;
   num=num/10;
   }
   String str=(temp==rev)?"Palindrome":"Not Palindrome";
   System.out.print(str);
  }
}