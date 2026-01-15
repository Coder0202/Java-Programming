//Merge Two Sorted Arrays (No Extra Space)
//Merge two sorted arrays in-place using the two-pointer method.
import java.util.*;
class mergeTwoSortedArrays
{ public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
    int a[]=new int[5];
    int b[]=new int[5];
    int c[]=new int[a.length+b.length];
   //First Input
  System.out.println("Enter First Element of Array");
  for(int i=0;i<a.length;i++)
     {
       a[i]=sc.nextInt();
     }
  //Second Input
 System.out.println("Enter Second Element of Array");
  for(int i=0;i<b.length;i++)
     {
       b[i]=sc.nextInt();
     }
 // Array sorting
 Arrays.sort(a);
 Arrays.sort(b);
   //logic
  if(a.length<=b.length)
    {
    for(int i=0,k=a.length;i<b.length;k++,i++)
       {
        if(i<a.length)
          {
          c[i]=a[i];
          }
          c[k]=b[i];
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