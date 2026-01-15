//Move Zeros to End
//Move all 0s to the end of the array while maintaining the order of non-zero elements.
import java.util.*;
class maintainingArraysAllZeroEnd
{ public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
    int a[]=new int[5];
    System.out.print("Enter Array Element");
    for(int i=0;i<a.length;i++)
       {
       a[i]=sc.nextInt();
       }
    System.out.println("Display Array Element");
    for(int i=0;i<a.length;i++)
       {
      System.out.print(a[i]+" ");
       }
   int j=0;
     for(int i=0;i<a.length;i++)
       {
       if(a[i]!=0)
       {
       a[j]=a[i];
       j++;
           }
       }
    while(j<a.length)
       {
         a[j]=0;
          j++;
        }
  System.out.println("");
  System.out.println("After Moving Zero Display Array Element");
    for(int i=0;i<a.length;i++)
       {
      System.out.print(a[i]+" ");
       }

  }
}
