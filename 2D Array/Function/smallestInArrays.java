//Find Smallest Element in an Array
//Write a function findMin(int arr[]) that returns the smallest element in the array.
//Call it from main()

import java.util.*;
class smallestInArrays
{ public static void main(String x[])
  {  Scanner sc=new Scanner(System.in);
     int a[]=new int[5];
     for(int i=0;i<a.length;i++)
      {
      a[i]=sc.nextInt();
      }
   int r=Smallest(a);
   System.out.print("Smallest Element:"+r);
   
  }
  public static int Smallest(int a[])
  { int min=a[0];
    for(int i=0;i<a.length;i++){
    if(a[i]<min)
      {
      min=a[i];
      }
    }
    return min;

  }

}