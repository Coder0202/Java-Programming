/*Q47. Write a Java program to print all Pronic numbers between 1 and n.
 A Pronic number is the product of two consecutive integers, i.e., n(n+1).
 Example: 2 (1×2), 6 (2×3), 12 (3×4) etc.
Explanation:
 Use a loop to check for each number from 1 to n. For each, use another loop to find if it can be expressed as x*(x+1).*/

import java.util.*;
class pronicNumbers
{ public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
    System.out.print("Enter Number:");
    int num=sc.nextInt();
 for(int j=1;j<=num;j++)
    {
     boolean flag=false;
    for(int i=1;i<=j;i++)
       {
        if(i*(i+1)==j)
         {
      System.out.println(j);        
         }
       }
    }
  }
}