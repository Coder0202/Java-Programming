//Q31. Write a java program to display 1 to nth Perfect Number.

import java.util.*;
class nThPerfect
{
public static void main(String x[])
{
   Scanner sc=new Scanner(System.in);
   System.out.print("Enter A Number");
   int num=sc.nextInt();
   int i=1,sum=0;
   while(i<=num)
   {
     int j=1;
      while(j<i)
     {
       if(i%j==0)
       {
       sum=sum+j;
       }
       j++;
    }
     if(sum==i)
    {
     System.out.println(sum);
   }
   sum=0;
   i++;
 }

}
}
