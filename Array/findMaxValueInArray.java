import java.util.*;
class findMaxValueInArray{
public static void main(String x[])
 { Scanner sc=new Scanner(System.in);
    int a[]=new int[5];
   System.out.print("Enter Element of Array:");
   for(int i=0;i<a.length;i++)
      { a[i]=sc.nextInt();
      }
    int max=0;
   for(int i=0;i<a.length;i++)
      { if(a[i]>max)
         {
          max=a[i];
         }
      }
  System.out.print("Max Element Is:"+max);
 }
}