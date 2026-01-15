//Q9. Write a program in java to count all distinct pairs for a specific difference
//Expected Output:
// The given array is:
// 5 2 3 7 6 4 9 8
// The distinct pairs for difference 5 are: [7, 2] [8, 3] [9, 4]
// Number of distinct pairs for difference 5 are: 3
import java.util.*;
class distinctPairsIs5
{ public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
    int a[]=new int[8];
    for(int i=0;i<a.length;i++)
       {
      a[i]=sc.nextInt();
       }
       boolean flag=false;
    for(int i=0;i<a.length;i++)
       { for(int j=(1+i);j<a.length;j++)
          {
           if(Math.abs(a[i]-a[j])==5)
             { flag=true;
              System.out.printf("(%d,%d)\n",a[i],a[j]);
              }
          }
       }
    System.out.print("");
    if(flag)
      System.out.println("Pair Found");
      else
      System.out.println("Pair Not Found");
 
  }
} 