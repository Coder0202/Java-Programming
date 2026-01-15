//Q19. Write a java program to find prime number of a array.

import java.util.*;
class findPrimeNumber
{ public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
    int a[]=new int[6];
   for(int i=0;i<a.length;i++)
      {
      a[i]=sc.nextInt();
      }
      for(int i=0;i<a.length;i++)
     {  int num=a[i];
        int count=0;
       for(int j=1;j<a.length;j++)
         { 

         if(num%j==0)
           {count++;}
         }

     if(count==2){System.out.println("Prime="+num);}else{System.out.println("not Prime"+num);}
     }
  }
}