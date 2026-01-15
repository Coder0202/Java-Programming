//7. Find Intersection of Two Arrays
// Problem:
//Print common elements in two arrays using brute force.
//Example:
//Input: arr1 = [1, 2, 3], arr2 = [2, 3, 4]  
//Output: 2, 3
import java.util.*;
class findIntersection
{ public static void main(String x[])
  { int a[]=new int[5];
    int b[]=new int[5];
   Scanner sc=new Scanner(System.in);
    for(int i=0;i<a.length;i++)
     {
     a[i]=sc.nextInt();
     }
    for(int i=0;i<b.length;i++)
     {
     b[i]=sc.nextInt();
     }
     Boolean flag=false;
    for(int i=0;i<a.length;i++)
     { for(int j=0;j<b.length;j++)
       {
        if(a[i]==b[j])
          {
           flag=true;
           System.out.println("Same Number:"+a[i]);
           break;
          }
       }
     }
 if(flag)
 System.out.println("Found Same Number");
  else
 System.out.println("Not Found Same Number");
 
  }
}