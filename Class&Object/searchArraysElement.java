//Q4. Search an Element in Array
//Class: ArraySearch
//Functions:
//void inputArray(int arr[])
//boolean searchElement(int arr[], int key)

import java.util.*;
class Search
{
 void inputArray(int arr[])
 {
 
 }
 boolean searchElement(int arr[], int key)
 { 
  for(int i=0;i<arr.length;i++)
     {
     if(arr[i]==key)
       {
       return true;
       }
     }
    return false;
  } 
}
class searchArraysElement
{ public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
    System.out.print("Enter size of Arrays:");
    int size =sc.nextInt();
    int a[]=new int[size];
    System.out.print("Enter Value of Arrays:");
    for(int i=0;i<a.length;i++)
    {
    a[i]=sc.nextInt();
    }
    System.out.print("Enter Value of key:");
    int key =sc.nextInt();
    Search s1=new Search();
    boolean search=s1.searchElement(a,key);
    System.out.print("Key Number is:"+search);
    
  
  }
}
