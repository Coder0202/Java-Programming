//WAP to create 3 x 3 matrix and find the second max from every column.
import java.util.*;
class secondMax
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
      int smax=Integer.MIN_VALUE;
	   int max=a[0][0];
	   for(int i=0; i<a.length; i++)
	   { for(int j=0; j<a[i].length; j++)
               {
	       if(a[i][j]>max)
		   {  smax=max;
	          max=a[i][j];
		   }
		   else if(a[i][j]>smax && a[i][j]!=max)
		   { 
                    smax=a[i][j];
		   }
               }
          }
    if(smax != Integer.MIN_VALUE)
     {  
      System.out.print("Second max Is:"+smax);

       } else {
       
      System.out.print("There is no seconod max value");
       }
    
  }
} 