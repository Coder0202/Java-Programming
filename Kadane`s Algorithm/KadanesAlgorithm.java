import java.util.*;
class KadanesAlgorithm
{
public static void main(String x[])
{ Scanner sc=new Scanner(System.in);
  System.out.print("Enter Value of Array:");
  int a[]=new int[5];
  for(int i=0;i<a.length;i++)
  {
   a[i]=sc.nextInt();
  }
  int curr=0;
  int maxSum=Integer.MIN_VALUE;
  
for(int i=0;i<a.length;i++)
{
 curr += a[i];
 if(curr>maxSum)
 {
  maxSum=curr;
 }
if(curr<0)
  {
   curr=0;
  }

}
System.out.print("Maxinum Sum:"+maxSum);  

}
}