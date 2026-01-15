//Q2. Calculate Sum of Array Elements
//Class: ArraySum
//Functions:
//void inputArray(int arr[])
//int calculateSum(int arr[])
//Logic: Traverse array and add all values to sum.

import java.util.*;
class sum
{
 void inputArray(int arr[])
 {

 }
 int calculateSum(int arr[])
 { int sum=0;
 for(int i=0;i<arr.length;i++)
  {
   sum=sum+arr[i];
  }
  return sum;
  }
}
class findSumOfArrays
{ public static void main(String x[])
  {
  Scanner sc=new Scanner (System.in);
  System.out.print("Enter Value of Arrays:");
  int arr[]=new int[6];
  for(int i=0;i<arr.length;i++)
  {
   arr[i]=sc.nextInt();
  }
  sum s1=new sum();
  int Sum=s1.calculateSum(arr);
  System.out.print("Sum of Arrays:"+Sum);

 }
}