// create function name as int findMax(int a[]) this function accepts an array as a parameter and finds the max value from array and returns it.

import java.util.*;
class maxGivenArrays
{ public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
    int b[]=new int[5];
   for(int i=0;i<b.length;i++)
       {
       b[i]=sc.nextInt(); 
       }
    int result=findmax(b);
    System.out.print("Max Number:"+result);
   
  }
  public static int findmax(int a[])
  {  int max=a[0];
    for(int i=0;i<a.length;i++)
       { if(a[i]>max)
        max=a[i];
       }
   return max;
   
  }

}