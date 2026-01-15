//4. Check If Array Is Sorted
 //Problem:
//Determine whether an array is sorted in non-decreasing order.
//Example:
//Input: [1, 2, 2, 3, 4]  
//Output: true
import java.util.*;
class ArrayIsSortedOrNot
{ public static void main(String x[])
  { Scanner sc =new Scanner(System.in);
     int a[]=new int[5];
   for(int i=0;i<a.length;i++)
    {
    a[i]=sc.nextInt();
  
    }
  Boolean flag=true;
  for(int i=0;i<a.length-1;i++)
  {
   if(a[i]>a[i+1])
     {flag=false;}
  }
 if(flag)
  System.out.print("Array Is Sorted");
  else
  System.out.print("Array Is Not Sorted");

  }
}
