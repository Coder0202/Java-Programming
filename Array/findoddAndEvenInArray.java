//Q4. Write a java program to find even and odd number in array.
import java.util.*;
class findoddAndEvenInArray{
 public static void main(String x[])
 { Scanner sc=new Scanner(System.in);
    int a[]=new int[5];
   System.out.println("Enter Array:");
   for(int i=0;i<a.length;i++)
     {
       a[i]=sc.nextInt();
     }
   for(int i=0;i<a.length;i++)
     {
       if(a[i]%2==0)
        {
        System.out.println("Even Number Is:"+a[i]);
        }else if(a[i]%2!=0)
           {
            System.out.println("Odd Number Is:"+a[i]);

           }else{ System.out.println("Invalid");}
    }
 }
}