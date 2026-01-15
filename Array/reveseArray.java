//Q7. Write a java program to display the reverse array.
import java.util.*;
class reveseArray{
 public static void main(String x[])
 { Scanner sc=new Scanner(System.in);
   int a[]=new int[5];
 System.out.print("Enter Array element:");
 for(int i=0;i<a.length;i++)
   {
    a[i]=sc.nextInt(); 
   }
 for(int i=(a.length-1);i>=0;i--)
     {
      System.out.print(a[i]+" ");
     }
  
 }
}