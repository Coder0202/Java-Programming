//Example:WAP to create two arrays of size 5 and merge them in third array
import java.util.*;
class margeTwoArray
{ public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
    int a[]=new int[5];
    int b[]=new int[5];
    int c[]=new int[a.length+b.length];
    System.out.print("Enter First Array");
    for(int i=0;i<a.length;i++)
       {
        a[i]=sc.nextInt();
       }
    System.out.print("Enter second Array");
    for(int i=0;i<a.length;i++)
       {
        b[i]=sc.nextInt();
       }
     if(a.length<=b.length)
       {
       for(int i=0,k=a.length;i<b.length;k++,i++)
          {
          if(i<a.length)
             {
             c[i]=a[i];
             }
             c[i]=b[i];
          }
       }
     System.out.println("Display first array");
	  for(int i=0;i<a.length;i++)
	  { System.out.printf("%d\t",a[i]);
	  }
	  System.out.printf("\nDisplay second array\n");
	  for(int i=0;i<b.length;i++)
	  { System.out.printf("%d\t",b[i]);
	  }
	  System.out.println("\nDisplay Merged Array\n");
	  for(int i=0;i<c.length;i++)
	  { System.out.printf("%d\t",c[i]);
	  }

  }
}