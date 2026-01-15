//Count Pairs with Given Sum
//Count how many pairs in an unsorted array sum up to a target using two pointers.

import java.util.*;
class countPairsWithGivenSum
{ public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
    int a[]=new int[5];
    System.out.println("Enter Array elemnet");
    for(int i=0;i<a.length;i++)
       {
      a[i]=sc.nextInt();
       }boolean flag=false;
        int count=0;
     System.out.print("Targetd element");
     int target=sc.nextInt();
    for(int i=0,j=a.length-1;i<j;)
     {
      if(a[i]+a[j]==target)
       {
       flag=true;
       count++;
        i++;
        j--;
       }else{j--;}
     }
   if(flag)
   System.out.print("All Pair Is:"+count);
   else
   System.out.print("Pair Not Found");

  }
}