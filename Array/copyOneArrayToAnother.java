//Q13. Write a java program to copy one array to another array.
import java.util.*;
class copyOneArrayToAnother 
{ public static void main(String args[])
  { Scanner sc=new Scanner(System.in);
    int a[]=new int[5];
    int b[]=new int[5];
     System.out.print("Enter Array Element:");
       for(int i=0;i<a.length;i++)
            {
       a[i]=sc.nextInt();
       b[i]=a[i];
            }
for(int i=0;i<a.length;i++)
    {
 System.out.println("Orignal Array:"+a[i]);
    }

  for(int i=0;i<a.length;i++)
    {
 System.out.println("Copy Array:"+b[i]);
    }

  }
}
