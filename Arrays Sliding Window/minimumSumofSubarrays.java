//Minimum Sum Subarray of Size K
//Find the minimum sum of a subarray with size k.
import java.util.*;
class minimumSumofSubarrays
{ public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
    int a[]=new int[5];
    System.out.print("Enter Array Element ");
    for(int i=0;i<a.length;i++)
    {
    a[i]=sc.nextInt();
    }
    System.out.print("Enter Value of k");
     int k=sc.nextInt();
     int Sum=0;
     int min=a[0]+a[1];
   for(int i=0;i<k;i++)
      {
     Sum=Sum+a[i];
      }
  for(int i=k;i<a.length;i++)
      {
     Sum=Sum+a[i]-a[i-k];
    if(Sum<min)
       {
      min=Sum;
       }
     }
  System.out.print("Minimum:"+min);
   
   
  }
}