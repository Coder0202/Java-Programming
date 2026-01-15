//Q18. Write a java program to remove duplicates values of array.

import java.util.*;
class FindDuplicatesValues
 { public static void main(String x[]) 
   { Scanner sc=new Scanner(System.in);
     int a[]=new int[5];
     System.out.print("Enter Array Element");
     for(int i=0;i<a.length;i++)
       {
       a[i]=sc.nextInt();
       }
    for(int i=0;i<a.length;i++)
       { for(int j=(i+1);j<a.length;j++)
          {
          if(a[i]==a[j])
            {
            System.out.printf("(%d,%d)",a[i],a[j]);
            break;
            }
          
          }
       }

   }
  
 }