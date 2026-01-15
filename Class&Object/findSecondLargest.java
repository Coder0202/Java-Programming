//Q11. Find Second Largest Element
//Class: ArraySecondLargest
//Functions:
//void inputArray(int arr[])
//int findSecondLargest()

import java.util.*;
class SecondLargest
{int a[];
void inputArray(int arr[])
{
a=arr;
}
int findSecondLargest()
{ int max,smax;
 if(a[0]>a[1])
  {
   max=a[0];
   smax=a[1];
  }
  else
 {
  max=a[1];
  smax=a[0];
 }
 for(int i=2;i<a.length;i++) 
 {
  if(a[i]>max)
   {
   smax=max;
   max=a[i];
   }else if(a[i]>smax)
    {
    smax=a[i];
    }
 }
 return smax;
}
}
class findSecondLargest
{ public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
    int a[]=new int[5];
    System.out.print("Enter Value of Array one:");
    for(int i=0;i<a.length;i++)
       {
       a[i]=sc.nextInt();
       }
   SecondLargest s1=new SecondLargest();
   s1.inputArray(a);
   int re=s1.findSecondLargest();
   System.out.print("Second Max Is:"+re);

  }
}