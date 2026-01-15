//Q22. Write a java program to Check Number Is Perfect Number or Not.

import java.util.*;
class perfect1Number
{
  public static void main(String x[])
  {
   Scanner sc=new Scanner(System.in);
   int num=sc.nextInt();
    int i=1,sum=0;
    while(i<num)
    {
      if(num%i==0)
     {
     sum=sum+i;
     }
     System.out.println(i);
     i++;
   }
String str=(sum==num)?"Perfect":"not perfect";
System.out.print(str);
}
}