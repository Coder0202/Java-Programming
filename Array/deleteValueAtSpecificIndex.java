//Q15. Write a java program to delete value at specific index of array.
//Input : 1 2 3 4 5
//Index : 2
//Output : 1 2 4 5
 
import java.util.*;
class deleteValueAtSpecificIndex
 { public static void main(String x[])
   { Scanner sc=new Scanner(System.in);
     int a[]=new int[5];
   for(int i=0;i<a.length;i++)
      {
       a[i]=sc.nextInt();
      }
   System.out.print("Enter Index:");
   int index=sc.nextInt();
  
   for(int i=0;i<a.length-1;i++)
      {
       System.out.print(a[i]);     
      }

   }
}
