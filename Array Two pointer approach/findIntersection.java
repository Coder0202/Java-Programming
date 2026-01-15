//Find Intersection of Two Sorted Arrays
//Return the intersection of two sorted arrays using two pointers.
import java.util.*;
class findIntersection
{ public static void main(String c[])
  { Scanner sc=new Scanner(System.in);
    int a[]=new int[5];
    int b[]=new int[5];
   System.out.print("Enter first Array Element");
   for(int i=0;i<a.length;i++)
      {
      a[i]=sc.nextInt();
      }
   System.out.print("Enter Second Array Element");
   for(int i=0;i<b.length;i++)
      {
      b[i]=sc.nextInt();
      }
   Boolean flag=false;
   int i=0;
   int j=0;
  while(i<a.length&&j<b.length)
     {
      
      if(a[i]==a[j])
        {
         flag=true;
         System.out.print(a[i]+" ");
         j++;
         i++;
        }
     
   }
   if(flag)
   System.out.println("Found");
   else
   System.out.println("Not Found");
  
  }
}