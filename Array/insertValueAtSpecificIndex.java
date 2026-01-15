//Q14. Write a java program to insert value at specific index of array.
//Input : 1 2 3 4 5
//Index : 2
//Value : 200
//Output : 1 2 200 3 4 5
import java.util.*;
class insertValueAtSpecificIndex 
{ public static void main(String args[])
  { Scanner sc=new Scanner(System.in);
    int a[]=new int[6];
   System.out.print("Enter Array Element:");  
       for(int i=0;i<a.length-1;i++)
            {
       a[i]=sc.nextInt();
            }
System.out.print("Enter Index value:");
int index=sc.nextInt();
System.out.print("Enter Insert value:");
int Insert=sc.nextInt();
System.out.print("Before Insert:");
for(int i=0;i<a.length;i++)
    {
  System.out.print(a[i]+" ");
    }
for(int i=(a.length-2);i>=index;i--)
   {
  a[i+1]=a[i];
   }
a[index]= Insert;
System.out.print("after Insert:");
for(int i=0;i<a.length;i++)
    {
  System.out.print(a[i]+" ");
    }
}
}