//Q8.Copy Array Elements into Another Array
//Class: ArrayCopy
//Functions:
//void inputArray(int arr[])
//int[] copyArray()
//Logic: Loop through source array and store elements into new array.

import java.util.*;
class ArrayCopy
{int a[];
 void inputArray(int arr[])
 {
  a=arr;
 }
 int[] copyArray()
 { int m[]=new int[5];
   for(int i=0;i<m.length;i++)
    {
    m[i]=a[i];
    }
  return m;
 }
}
class CopyArrayElements 
{ public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
    ArrayCopy a1=new ArrayCopy();
    int a[]=new int[5];
    for(int i=0;i<a.length;i++)
    {
    a[i]=sc.nextInt();
    }
   a1.inputArray(a);
   int[] result = a1.copyArray();
   for(int i=0;i<result.length;i++)
   {
   System.out.print(" "+result[i]);
   }
  }
}

