//Q1. Find Maximum Element in Array
//Class: ArrayMax
//Functions:
//void inputArray(int arr[]) → take array input
//int findMax(int arr[]) → display maximum element
//int findMin(int arr[]) → display minimum element

import java.util.*;
class Arrays
{  void inputArray(int arr[])
 {
 }
int findMax(int arr[])
{  int max=a[0];
   for(int i=0;i<arr.length;i++)
     {
      if(a[i]>max)
         {
         max=a[i];
         }
    
     } 
   return max;

}
int findMin(int arr[])
{  int mix=a[0];
   for(int i=0;i<arr.length;i++)
     {
      if(a[i]<min)
         {
         min=a[i];
         }
    
     } 
   return min;

}
}
class findArraysMinMax
{ public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
    Arrays a1=new Arrays();
    int arr[]=new arr[5];
   System.out.print("Enter Value Of Arrays:")
   for(int i=0;i<arr.length;i++)
   {
    arr[i]=sc.nextInt();
   }
  int max=a1.findMax(arr);
  int min=a1.findMin(arr);
  System.out.print("Max Value Of Arrays:"+max)
  System.out.print("Min Value Of Arrays:"+min)
 
 
  
  }
}