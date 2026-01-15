//Sum of Two Numbers Equals Target
//Given a sorted array and a target, check if there are two numbers that sum up to the target.
import java.util.*;
class twoNumbersEqualsTarget
{ public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
     int a[]=new int[5]; 
    System.out.println("Enter Array Elemnet");
    for(int i=0;i<a.length;i++)
       {
       a[i]=sc.nextInt();
       }
      System.out.println("Enter Array Elemnet");
      int target=sc.nextInt();
      Arrays.sort(a);
     int sum=0;
      boolean flag=false;
     for(int i=0,j=a.length-1;i<j;)
       {
        if(a[i]+a[j]==target)
         { 
         System.out.printf("(%d,%d)",a[i],a[j]);
           i++;
           j--;
         }else{
              j--;
              }
       }
    }
}
