//Q14. Find Pair of Elements with Given Sum
//Class: ArrayPairSum
//Functions:
//void inputArray(int arr[])
//void findPairs(int target)
//Logic: Check all pairs (i, j) where arr[i] + arr[j] == target.
import java.util.*;
class PairSum
{ int a[];
  void inputArray(int arr[])
  {
   a=arr;
  }
  void findPairs(int target)
  {
   for(int i=0;i<a.length;i++)
    {for(int j=1;j<a.length-1;j++)
       {
       if(a[i]+a[j]==target)
         {
        System.out.print("("+a[i]+" "+a[j]+")");
         }
       }
   }
  }
}
class findPair
{ public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
    PairSum s1=new PairSum();
    int a[]=new int[5];
    System.out.print("Enter Value of Arrays:");
    for(int i=0;i<a.length;i++)
    {
    a[i]=sc.nextInt();
    }
    System.out.print("Enter Value of Target:");
    int c=sc.nextInt();
    s1.inputArray(a);
    s1.findPairs(c);
  
  }
}