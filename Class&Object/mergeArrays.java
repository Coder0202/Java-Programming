//Q9. Merge Two Arrays
//Class: ArrayMerge
//Functions:
//void inputArray(int arr1[], int arr2[])
//int[] mergeArrays()
//Logic: Create new array of size arr1.length + arr2.length and copy both arrays into it.

import java.util.*;
class Merge
{ int []a,b;
void inputArray(int arr1[], int arr2[])
{
 a=arr1;
 b=arr2;
}
int[] mergeArrays()
{
int c[]=new int[a.length+b.length];
 for(int i=0;i<a.length;i++)
 {
  c[i]=a[i];
 }
 
 for(int i=0;i<b.length;i++)
 {
  c[i+a.length]=b[i];
 }
return c;
}
}
class mergeArrays
{ public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
    Merge m1=new Merge();
    int a[]=new int[5];
    int b[]=new int[5];
    for(int i=0;i<a.length;i++)
      {
       a[i]=sc.nextInt();
      }
   System.out.println("-------------------------------------------------");
    for(int i=0;i<b.length;i++)
      {
       b[i]=sc.nextInt();
      }
    m1.inputArray(a,b);
    int result[]=m1.mergeArrays();
     System.out.println("Marge Arrays");
    for(int i=0;i<result.length;i++)
      {
    System.out.print(" "+result[i]);
      }
  }
}