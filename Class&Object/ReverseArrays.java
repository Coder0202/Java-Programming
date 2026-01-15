//Q6. Reverse the Array
//Class: ArrayReverse
//Functions:
//void inputArray(int arr[])
//void reverseArray(int arr[])

import java.util.*;
class ArrayReverse
{
 void inputArray(int a[])
 {
 }
 void reverseArray(int a[])
 { int temp=0;
  for(int i=0,j=a.length-1;i<j;i++,j--)
  {
   temp=a[i];
   a[i]=a[j];
   a[j]=temp;
  }
 for(int i=0;i<a.length;i++)
  {
 System.out.print(" "+a[i]+" ");
  }
 }
}
class ReverseArrays
{ public static void main(String x[])
  { int a[]=new int[5];
    Scanner sc=new Scanner(System.in);
    ArrayReverse a1=new ArrayReverse();
    System.out.print("Enter Value of Arrays:");
    for(int i=0;i<a.length;i++)
    {
    a[i]=sc.nextInt();
    }
    a1.reverseArray(a);
   
  }
}