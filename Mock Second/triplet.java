//Q10. Write a Java program to find all unique triplets in the array whose sum is zero using the pointer technique. 
 
 import java.util.*;
class triplet { 
public static void main(String x[])
   {
     int a[]={-1, 0, 1, 2, -1, -4};
    System.out.println("Display Array Element");
    for(int i=0;i<a.length;i++)
       {
       System.out.print(a[i]);
       }
     boolean flag=false;
    for(int i=0;i<a.length-3;i++)
       { for(int j=i;j<a.length-2;j++)
          { for(int k=i+1;j<a.length;k++)
          {
            if(a[i]+a[j]+a[k]==0){
              flag=true;
             System.out.println("("+a[i]+","+a[j]+","+a[k]+")");
              break;
            }
               }
           
               }
         if(flag)
         System.out.println("triplet found");
         else
         System.out.println("triplet not found");
       }      
   }
 }
