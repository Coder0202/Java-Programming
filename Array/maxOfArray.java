//Q3. Write a java program to find maximum and minimum number in array.
import java.util.*;
class maxOfArray{
 public static void main(String x[])
 { Scanner sc=new Scanner(System.in);
  int a[]=new int[5];
  for(int i=0;i<a.length;i++)
  {
   a[i]=sc.nextInt();
    
  }
  int max=0;
   for(int i=0;i<a.length;i++)
  {
  if(a[i]>max)
   {
   max=a[i];
    }    
  }
System.out.print("Max Number Is:"+max);
 int mix=a[0];
 for(int i=0;i<a.length;i++)
  {
  if(a[i]<mix)
   {
   mix=a[i];
    }    
  }

 System.out.print("Mix Number Is:"+mix);
 }
}