//12. Write a program to create an array of size and arrange all values in ascending order?
import java.util.*;
class ascending{
    public static void main (String x[])
    {
        Scanner sc=new Scanner(System.in);
        int a[]=new int[5];
        System.out.print("Enter Array element:");
        for(int i=0;i<a.length;i++)
        {
            a[i]=sc.nextInt();
        }
        for(int i=0;i<a.length;i++)
        {  for(int j=(i+1);j<a.length;j++)
        {
            if(a[i]>a[j]){
           int temp=a[i];
           a[i]=a[j];
           a[j]=temp;  
            }
        }
          
        }
    for(int i=0;i<a.length;i++)
        {
            System.out.print("  "+a[i]);
        }
    }
}