//2. Check for Triplets with Zero Sum
//Problem:
//Check if any three elements in the array sum to 0.
//Example:
//Input: [-1, 0, 1, 2, -1, -4]  
//Output: (-1, 0, 1), (-1, -1, 2)
import java.util.*;
class tripletsWithZeroSum
 { public static void main(String x[])
   {
     int a[]={-1, 0, 1, 2, -1, -4};
    System.out.println("Display Array Element");
    for(int i=0;i<a.length;i++)
       {
       System.out.print(a[i]+" ");
       }
       System.out.println();
     boolean flag=false;
    for(int i=0;i<a.length-2;i++)
       { for(int j=i+1;j<a.length-1;j++)
          { for(int k=j+1;k<a.length;k++)
          {
            if(a[i]+a[j]+a[k]==0){
              flag=true;
             System.out.println("("+a[i]+","+a[j]+","+a[k]+")");
             break;
            }
               }
           
               }
       }      
       if(flag)
         System.out.println("triplet found");
         else
         System.out.println("triplet not found");
   }
 }
