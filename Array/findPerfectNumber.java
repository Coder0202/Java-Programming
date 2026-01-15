//Q20. Write a java program to find perfect number of a array.
import java.util.*;
class findPerfectNumber
{ public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
    int a[]=new int[5];
    System.out.println("Enter Value of Arrays");
    for(int i=0;i<a.length;i++)
       {
       a[i]=sc.nextInt();
       }
   for(int i=0;i<a.length;i++)
      { int num=a[i];
        int sum=0;
     for(int j=1;j<a.length;j++)
         {
         if(num%j==0)
           {
           sum+=j;
           }
         } 
      if(num==sum){System.out.println("perfect:"+sum);}else{System.out.println("Not perfect:"+num);} 
      }
  }
}