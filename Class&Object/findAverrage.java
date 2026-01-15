//Q3. Calculate Average of Array Elements
//Class: ArrayAverage
//Functions:
//void inputArray(int arr[])
//double findAverage(int arr[])
//Logic: Use sum ÷ total elements.

import java.util.Scanner;
class Average
{
 void inputArray(int arr[])
 {
 }
 double findAverage(int arr[])
 { int sum=0;
  for(int i=0;i<arr.length;i++)
     {
      sum=sum+arr[i];
     }
  return sum*6;
 }
}
class findAverrage
{ public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
    int a[]=new int[6];
    System.out.print("Enter Arrays element:");
    for(int i=0;i<a.length;i++)
     {
      a[i]=sc.nextInt();
     }

    Average a1=new Average();
    double Ave=a1.findAverage(a);
    System.out.print("Average of Arrays:"+Ave);
  
  }
}
