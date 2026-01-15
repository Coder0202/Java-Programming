//Q13. Remove Duplicate Elements from Array
//Class: ArrayRemoveDuplicate
//Functions:
//void inputArray(int arr[])
//int[] removeDuplicate()
//Logic: Use nested loop, copy only unique elements to new array.
import java.util.*;
class Duplicate
{ int []a;
  void inputArray(int arr[])
  {
   a=arr; 
  }
  int[] removeDuplicate()
  {
   int V[]=new int[a.length];
   int j=0;
   V[j++]=a[0];
   for(int i=0;i<a.length-1;i++)
      {        
       if(a[i]!=a[i+1])
         {
         V[j]=a[i+1];
          j++;
         }
      }
    return V;
  }
}
class FindDuplicate
{ public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
    Duplicate d1=new Duplicate();
     int []a=new int[5];
    System.out.print("Enter Value Of Arrays:");
    for(int i=0;i<a.length;i++)
    {
     a[i]=sc.nextInt();
    }
    d1.inputArray(a);
    int result[]=d1.removeDuplicate();
     for(int i=0;i<a.length;i++)
    {
     System.out.print(" "+result[i]);

    }
   
  }
}