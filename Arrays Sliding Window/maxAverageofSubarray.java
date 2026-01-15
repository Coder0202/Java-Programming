//Find Max Average of Subarray of Size K
//Find the maximum average of any subarray of size k.
import java.util.*;
class maxAverageofSubarray
{ public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
    int a[]=new int[5];
    System.out.println("Enter Array Element");
    for(int i=0;i<a.length;i++)
       {
       a[i]=sc.nextInt();
       }
     System.out.println("Enter Value of k");
      int k=sc.nextInt();
     int sum=0;
     int max=0;
     Boolean flag=false;
   for(int i=0;i<k;i++)
      {
      sum=sum+a[i];
      }
  for(int i=k;i<a.length;i++)
      {
      sum=sum+a[i]-a[i-k];
       sum=sum/k;
      if(sum>max)
        {
        max=sum;
        }
     }
 System.out.print("Maximum Average Is:"+max);
  
}
}