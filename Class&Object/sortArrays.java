//Q7. Sort Array in Ascending Order
//Class: ArraySort
//Functions:
//void inputArray(int arr[])
//void sortArray()
//Logic: Use Bubble Sort / Selection Sort.
import java.util.*;
class ArraySort
{
int a[];
void inputArray(int arr[])
{
 a=arr;
}
void sortArray()
 { 
  for(int j=0;j<a.length-1;j++)
   { for(int i=0;i<a.length-1-j;i++)
   if(a[i]<a[i+1])
     {
      int temp=a[i];
      a[i]=a[i+1];
       a[i+1]=temp;
     }
   }
  
 for(int i=0;i<a.length;i++)
   { 
   System.out.print(" "+a[i]);
   }
 }
}
class sortArrays
{ public static void main(String x[])
  {  Scanner sc=new Scanner(System.in);
    int a[]=new int[6];
   System.out.print("Enter Value of Arrays:");
    for(int i=0;i<a.length;i++)
   { 
   a[i]=sc.nextInt();
   } 
   ArraySort a1=new ArraySort();
    a1.inputArray(a);
    a1.sortArray();
  
  }
}