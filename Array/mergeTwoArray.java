//Q9. Write java program to merge two array and display it.
import java.util.*;
class mergeTwoArray
{ public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
     int a[]=new int[5];
     int b[]=new int[5];
     int c[]=new int[a.length+b.length];
    for(int i=0;i<a.length;i++)
       {
       System.out.println("Enter First Array Element:");
       a[i]=sc.nextInt();
       c[i]=a[i];
       

       }
      System.out.println("<-------------------------------------------------------------------------------------------------->");
      for(int i=0;i<b.length;i++)
       {
       System.out.println("Enter Second Array Element:");
       b[i]=sc.nextInt();
        c[i+a.length]=b[i];

       }
    for(int i=0;i<c.length;i++)
       {
       System.out.print(c[i]+" ");
       }

  
  }
}