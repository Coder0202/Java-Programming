//Q5.Count Even and Odd Numbers
//Class: ArrayEvenOdd
//Functions:
//void inputArray(int arr[])
//int countEven(int arr[])
//int countOdd(int arr[])
//Logic: Use % 2 == 0 check.

import java.util.*;
class ArrayEvenOdd
{ 
 void inputArray(int arr[])
 {
 }
 int countEven(int arr[])
 { int count=0;
  for(int i=0;i<arr.length;i++)
  {
  if(arr[i]%2==0)
   { 
    count++;
   }
   }
 return count;
  }
 int countOdd(int arr[])
 { int count=0;
  for(int i=0;i<arr.length;i++)
  {
  if(arr[i]%2!=0)
   { 
    count++;
   }
 }
 return count;
}
}
class findcountEvenOdd
{ public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
    ArrayEvenOdd a1=new ArrayEvenOdd();
    int arr[]=new int[5];
    System.out.print("Enter Value of Arrays:");
    for(int i=0;i<arr.length;i++)
    {
     arr[i]=sc.nextInt();
    }
  int a=a1.countEven(arr);
  int b=a1.countOdd(arr);
  System.out.println("Count of Even Number:"+a);
  System.out.println("Count of Odd Number:"+b);

  }

} 