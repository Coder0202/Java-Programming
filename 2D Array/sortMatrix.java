//Q2. WAP to create  matrix of 3 x 3 and sort the column data  and display it
import java.util.*;
class sortMatrix
{ public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
     int a[][]=new int[3][3];
       System.out.print("Enter Value of 1st Matrix");
    for(int i=0;i<a.length;i++)
    { for(int j=0;j<a[i].length;j++)
        {
         a[i][j]=sc.nextInt();
        }
    }
    for(int i=0;i<a.length;i++)
    { for(int j=0;j<a[i].length;j++)
        {
         System.out.print("\t"+a[i][j]);
        }
      System.out.println("");
    }
    System.out.println("");
    for(int i=0;i<a.length;i++)
    {
       Arrays.sort(a[i]);
        
    }

    for(int i=0;i<a.length;i++)
    { for(int j=0;j<a[i].length;j++)
        {
         System.out.print("\t"+a[j][i]);
        }
      System.out.println("");
    }
   
  }
}
