//3. Count All Pairs with Difference k
 //Problem:
//Find all pairs (i, j) such that |arr[i] - arr[j]| = k.
//Example:
//Input: arr = [1, 5, 3, 4, 2], k = 2  
//Output: (1,3), (5,3), (3,1), (4,2)
import java.util.*;
class countAllPairs
{ public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
    int a[]=new int[5];
    System.out.print("Enetr Array Element:");
    for(int i=0;i<a.length;i++)
      {
      a[i]=sc.nextInt();
      }
      System.out.print("Enter Value Of K:");
      int k=sc.nextInt();
       Boolean flag=false;
    for(int i=0;i<a.length;i++)
      { for(int j=i+1;j<a.length;j++)
        {
         if(Math.abs(a[i]-a[j])==k)
           {
           flag=true;
            System.out.printf("(%d,%d)",a[i],a[j]);
            break;
           }
           
        }
      }
   if(flag)
   System.out.print("pair found");
   else
   System.out.print("pair not found");
 }
}