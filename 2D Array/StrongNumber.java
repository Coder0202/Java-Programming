//Q2. Write a java program to print 1 to nth Strong number. 
import java.util.*;
class StrongNumber
{ public static void main(String x[])
  {
  Scanner sc=new Scanner(System.in);
  int num=sc.nextInt();
  for(int i=1;i<=num;i++)
    {
      int temp=i,f=1;
     while(i!=0)
     {
      int r=i%10;
      i=i/10;
      for(int j=1;j<r;j++)
         {
          f=f*j;
         }
      int sum=sum+f;
      }
    }
  }
}