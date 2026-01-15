//Q7. Write a java program to find union array & intersection array of a two array.
import java.util.*;
class intersection
{
public static void main(String x[])
 { Scanner sc=new Scanner (System.in);
   int a[]=new int[5];
   int b[]=new int[5];
   System.out.print("Enter Array Elemnet:");
   for(int i=0;i<a.length;i++)
      {
      a[i]=sc.nextInt(); 
      }
    System.out.print("Enter Array Elemnet:");

   for(int i=0;i<b.length;i++)
      {
      b[i]=sc.nextInt(); 
      }
     Boolean flag=false;
  for(int i=0;i<a.length;i++)
      { for(int j=1;j<b.length;j++)
          {
         if( a[i]==b[j])
           {
            flag=true;
          System.out.println("intersection:"+a[i]);
            break;
           } 
         }
     }
 
  if(flag)
    {
     System.out.print("Same Found");
    }else{
     System.out.print(" Not Same Found");

   }


 }
}
 