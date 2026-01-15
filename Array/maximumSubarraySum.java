//1. Find the Maximum Subarray Sum (Brute Force)
// Problem:Find the maximum sum of any subarray.
//Example:
//Input: [-2, 1,  -3,   4,   -1,  2,  1,   -5.  ,4]  
//Output: 6.  (from subarray [4,-1,2,1])

import java.util.*;
class maximumSubarraySum
{ public static void main(String x[])
  { Scanner sc=new Scanner (System.in);
   int a[]={-2, 1, -3, 4, 2, 1, -5, 4};
     int b=4;
    System.out.print("Display array element:");
    for(int i=0;i<a.length;i++)
       {
       System.out.println("\t"+a[i]);
       }  
    int max=Integer.MIN_VALUE;
    int sum=0;
   for(int i=0;i<a.length-b;i++)
    { for(int j=i;j<i+b;j++)
       {
       sum=sum+a[j];
        }
    }
  if(sum>max) 
     { 
     max=sum;
     } 
     System.out.print("Max Is:"+max);
  
    }
}