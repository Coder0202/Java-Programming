//Write a Java program to print the elements of a given n × n matrix in spiral order, and then print the same matrix in reverse spiral order.
//Example:
//	Input:
//1  2  3
//4  5  6
//7  8  9
//Output Spiral: 1 2 3 6 9 8 7 4 5  
//Output Reverse Spiral: 5 4 7 8 9 6 3 2 1
import java.util.*;
class spiralorder
{ public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
    System.out.print("Enter Value of Matrix");
    int a[][]=new int[3][3];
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
System.out.println("");
    int left=0;
    for(int j=0;j<a.length;j++)
       {
       System.out.print("\t"+a[left][j]);
       }
     int buttam=2;
    for(int j=1;j<a.length;j++)
       {
       System.out.print("\t"+a[j][buttam]);
       }
    int right=2;
    for(int j=1;j>=0;j--)
       {
       System.out.print("\t"+a[right][j]);
       }
    for(int j=1;j<a.length-1;j++)
       {
       System.out.print("\t"+a[j][left]);
       }
     int c=1;
    for(int j=1;j<a.length-1;j++)
       {
       System.out.print("\t"+a[j][c]);
       }
System.out.println("");
System.out.println("");
      int g=1;
    for(int j=1;j<a.length-1;j++)
       {
       System.out.print("\t"+a[j][g]);
       }
     for(int j=1;j<a.length-1;j++)
       {
       System.out.print("\t"+a[j][left]);
       }
      int r=2;
     for(int j=0;j<a.length;j++)
       {
       System.out.print("\t"+a[r][j]);
       }
     int t=2;
     for(int j=1;j>=0;j--)
       {
       System.out.print("\t"+a[j][t]);
       }
      int e=0;
     for(int j=1;j>=0;j--)
       {
       System.out.print("\t"+a[e][j]);
       }




     
   }
}