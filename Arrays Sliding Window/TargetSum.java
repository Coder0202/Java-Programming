//Check if Subarray with Given Sum Exists
//For a given sum, check if there’s a subarray with that sum using sliding window

import java.util.*;
class TargetSum
{ public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
    int a[]=new int[5];
    System.out.println("Enter Array Element");
    for(int i=0;i<a.length;i++)
       {
       a[i]=sc.nextInt();
       }
    System.out.print("Enter Value of k:");
    int k=sc.nextInt();
    System.out.print("Enter Value of Targeted Sum:");
    int target=sc.nextInt();
    int sum=0;
    boolean flag=false;
   for(int i=0;i<k;i++)
      {
      sum=sum+a[i];         
      }
      if(sum==target){
         flag=true;
         }
   for(int i=k;i<a.length;i++)
      {
      sum=sum+a[i]-a[i-k];
      if(sum==target)
        
         flag=true;
          break; 

      }
      if(flag)
        {
        System.out.print("Given Sum Exists in Arrays");
        }else{
        System.out.print("Given Sum Not Exists in Arrays");
        }
  }
}