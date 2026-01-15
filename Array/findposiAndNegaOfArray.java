//Q5. Write a java program to find positive and negative number in array.
import java.util.*;
class findposiAndNegaOfArray 
 { public static void main(String x[])
   { Scanner sc=new Scanner(System.in);
     int a[]=new int[5];
    for(int i=0;i<a.length;i++)
     {
      a[i]=sc.nextInt();
     }
    for(int i=0;i<a.length;i++)
     {
     if(a[i]>0)
         {
     System.out.println("Positive Number Is:"+a[i]);
         }
      else if
        (a[i]<0)
         {
        System.out.println("Negative Number Is:"+a[i]);
         }
     }

   }
 }