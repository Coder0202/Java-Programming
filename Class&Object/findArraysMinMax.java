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
{  int max=arr[0];
   for(int i=0;i<arr.length;i++)
     {
      if(arr[i]>max)
         {
         max=arr[i];
         }
    
     } 
   return max;

}
int findMin(int arr[])
{  int min=arr[0];
   for(int i=0;i<arr.length;i++)
     {
      if(arr[i]<min)
         {
         min=arr[i];
         }
    
     } 
   return min;

}
}
class findArraysMinMax
{ public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
    Arrays a1=new Arrays();
    System.out.print("Enter Size of Array:");
    int a=sc.nextInt();
    int arr[]=new int[a];
   System.out.print("Enter Value Of Arrays:");
   for(int i=0;i<arr.length;i++)
   {
    arr[i]=sc.nextInt();
   }
  int max=a1.findMax(arr);
  int min=a1.findMin(arr);
  System.out.println("Max Value Of Arrays:"+max);
  System.out.println("Min Value Of Arrays:"+min);
 
 
  
  }
}