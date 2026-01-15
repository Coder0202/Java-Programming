//Q11. Print array elements at even indices.
//Input: arr = [4, 9, 7, 11, 6]
//Output: 4 7 6
//Explanation: Even indices → 0, 2, 4 → elements 4, 7, 
import java.util.*;
class findEvenIndices{
 public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
    int a[]=new int[5];
    for(int i=0;i<a.length;i++)
      { System.out.print("Enter Array element:");
       a[i]=sc.nextInt();
      }
   System.out.println();
    for(int i=0;i<a.length;i+=2)
    {
    System.out.println("Even Indices:"+a[i]);
    }

 }
}