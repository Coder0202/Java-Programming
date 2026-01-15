//Reverse an Array In-Place
//Reverse an array using the two-pointer technique.

import java.util.*;
class ReversenAArray 
{ public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
    int a[]=new int[5];
    System.out.print("Enter Array element");
    for(int i=0;i<a.length;i++)  
       {
       a[i]=sc.nextInt();
       }
       int temp=0;
    for(int i=0,j=a.length-1;i<j;i++,j--)
        { 
            temp=a[i];
            a[i]=a[j];
            a[j]=temp;

                 
 
        }
    for(int i=0;i<a.length;i++)  
       {
         System.out.printf("%d\t",a[i]);
       }
  }
}