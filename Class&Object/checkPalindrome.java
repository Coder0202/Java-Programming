//Q12. Check Array is Palindrome or Not
//Class: ArrayPalindrome
//Functions:
//void inputArray(int arr[])
//boolean isPalindrome()
//Logic: Compare arr[i] with arr[n-i-1].

import java.util.*;
class ArrayPalindrome
{ int a[];
 void inputArray(int arr[])
 {
 a=arr;
 }
 boolean isPalindrome()
 {
 for(int i=0,j=a.length-1;i<j;i++,j--)
  {
   if(a[i]!=a[j])
      {
      return false;
      }
  }
  return true;
 }
}
class checkPalindrome
{
public static void main(String x[])
{ Scanner sc=new Scanner(System.in);
  ArrayPalindrome a1=new ArrayPalindrome();
  int a[]=new int[5];
  System.out.print("Enter Value of Array :");
    for(int i=0;i<a.length;i++)
       {
       a[i]=sc.nextInt();
       }
  a1.inputArray(a);
  boolean p=a1.isPalindrome();
  System.out.print(p);

}
}