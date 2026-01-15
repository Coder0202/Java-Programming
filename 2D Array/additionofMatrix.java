//Q1. WAP to create two matrix of 3 x3  and calculate addition of two matrix and store in third matrix

import java.util.*;
class additionofMatrix
{ public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
    int a[][]=new int[3][3];
    int b[][]=new int[3][3];
    int c[][]=new int[3][3];
    System.out.print("Enter value of Matrix 1st");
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
   System.out.print("Enter value of Matrix 2st");
    for(int i=0;i<b.length;i++)
     { for(int j=0;j<b[i].length;j++)
         {
         b[i][j]=sc.nextInt();
         }
       }
    for(int i=0;i<b.length;i++)
     { for(int j=0;j<b[i].length;j++)
         {
         System.out.print("\t"+b[i][j]);
         }
       System.out.println("");
    }
System.out.println("");
    System.out.println("Addition Of Two Matrix");
    
    for(int i=0;i<c.length;i++)
     { for(int j=0;j<c[i].length;j++)
         {
         c[i][j]=a[i][j]+b[i][j];
         }
       }
   for(int i=0;i<c.length;i++)
     { for(int j=0;j<c[i].length;j++)
         {
         System.out.print("\t"+c[i][j]);
         }
       System.out.println("");
       }


  }
}
