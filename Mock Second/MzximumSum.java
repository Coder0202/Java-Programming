//Q8. Write a Java program to find the maximum sum of any contiguous subarray of size k from a given array. Concept tested: Fixed-size sliding window for subarray sums. 
  
 //Input: arr = [2, 1, 5, 1, 3, 2], k = 3 
 //Output: 9 
 //Explanation: Subarray [5,1,3] has the maximum sum = 9 
import java.util.*;
class MzximumSum
 { public static void main(String x[])
   { Scanner sc=new Scanner(System.in);
     System.out.print("Enter Value Of Arrays:");
     int a[]=new int[6];
    for(int i=0;i<a.length;i++)
     {
     a[i]=sc.nextInt();
     } int sum=0,k=3;
   for(int i=0;i<=k;i++)
      {
      sum=sum+a[i];
      } int max=sum;
    for(int i=k;i<a.length-k;i++)
      {
       sum=sum+(a[i]-a[i-k]);
       if(sum>max)
         {
          max=sum;
         }
      }
    System.out.print(max);
     

   }
}