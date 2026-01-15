//create two 3 x 3 matrix and perform its multiplication and store in third matrix
import java.util.*;
class multiplicationOfTwoMatrixInThird
{ public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
    int a[][]=new int[3][3];
    int b[][]=new int[3][3];
    int c[][]=new int[3][3];
 System.out.println("Enter Element Of First Matrix");  
   for(int i=0;i<a.length;i++) 
      { for(int j=0;j<a[i].length;j++)
           {
          a[i][j]=sc.nextInt();
           }
      } 
System.out.println("Enter Element Of Second Matrix");  
   for(int i=0;i<b.length;i++) 
      { for(int j=0;j<b[i].length;j++)
           {
          b[i][j]=sc.nextInt();
           }
      }int sum=0;
  for(int i=0;i<b.length;i++) 
      { for(int j=0;j<b[i].length;j++)
           { for(int k=0;k<a[i].length;k++)
                {
                sum=sum+(a[i][j]*b[i][j]);
                }
             c[i][j]=sum;
           }
      }
System.out.println("Print Element Of First Matrix");  
   for(int i=0;i<a.length;i++) 
      { for(int j=0;j<a[i].length;j++)
           {
          System.out.print(a[i][j]+" ");          
           }
          System.out.println(""); 
      }
System.out.println("Print Element Of Second Matrix");  
   for(int i=0;i<b.length;i++) 
      { for(int j=0;j<b[i].length;j++)
           {
          System.out.print(b[i][j]+" ");          
           }
          System.out.println(""); 
      }
System.out.println("Print Element Of Third Matrix");  
   for(int i=0;i<b.length;i++) 
      { for(int j=0;j<b[i].length;j++)
           {
          System.out.print(c[i][j]+" ");          
           }
          System.out.println(""); 
      }

  }
} 