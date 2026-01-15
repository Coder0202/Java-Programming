/*
1. Longest Subarray With Sum ≤ K
Description:
Given an integer list nums and integer k, return the maximum length of a contiguous subarray whose sum is ≤ k.
Example:
Input: nums=[2,3,1,2,4], k=7
Output: 3
Explanation: [3,1,2] has sum 6 ≤ 7.
*/
import java.util.*;
class LongestSubarray
{
   public static void main(String x[])
   {
   List list =new ArrayList();
   list.add(10);
   list.add(10);
   list.add(10);
   list.add(10);
   list.add(10);
  int result= LongestSubarray.findSubarray(list,30);
  System.out.print(result);
   
   }
   
   public static int findSubarray( List nums,int k)
   {
	   int r=0;
	   int l=0;
	   int b=0;
	   int sum=0;
       for( r=0;r<nums.size();r++)
	   {
		 sum=sum+(int)nums.get(r); 
		  
		  while(sum>k&&l<=r)
		  {
			  sum=sum-(int)nums.get(l);
			  l++;
		  }
		  int length=r-l+1;
		  if(length>b)
		  {
			  b=length;
		  }

	   }
   		 return b;
   }
} 