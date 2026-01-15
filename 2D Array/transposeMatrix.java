// create 3 x 3 matrix and transpose matrix 
import java.util.*;
class transposeMatrix
{ public static void main(String x[])
  {Scanner sc  = new Scanner(System.in);
   int a[][]=new int[3][3];
   System.out.print("Enter Element Of Matrix");  
   for(int i=0;i<a.length;i++) 
      { for(int j=0;j<a[i].length;j++)
           {
          a[i][j]=sc.nextInt();
           }
      } 
  //Before transpose 
  System.out.println("Before transpose"); 
  for(int i=0;i<a.length;i++) 
      { for(int j=0;j<a[i].length;j++)
           {
          System.out.print(a[i][j]+"  ");
           }
       System.out.println();
      }  
 //After Transpose
 System.out.println("After transpose");
 for(int i=0;i<a.length;i++) 
      { for(int j=0;j<a[i].length;j++)
           {
          System.out.print(a[j][i]+"  ");
           }
       System.out.println();
      } 
  }

}