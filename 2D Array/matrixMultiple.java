//WAP to create two matrix of 3 x 3 and perform matrix multiple on two matrix and store its result in 3rd matrix
import java.util.*;
class matrixMultiple
{ public static void main(String x[])
  { Scanner sc= new Scanner(System.in);
     int a[][]=new int[3][3];
     int b[][]=new int[3][3];
     int c[][]=new int[3][3];
    System.out.print("Enter Value of 1st");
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
    for(int i=0;i<b.length;i++)
      { for(int j=0;j<b[i].length;j++)
          { int sum=0;
          for(int k=0;k<a[i].length;k++)
            {
             sum=sum+a[i][k]*b[k][j];
            }
           c[i][j]=sum;
          }
      } 
System.out.println("");
    for(int i=0;i<b.length;i++)
      { for(int j=0;j<b[i].length;j++)
          {
          System.out.print("\t"+c[i][j]);
          }
        System.out.println("");
      }  
  }
}
