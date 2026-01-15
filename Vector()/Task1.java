/*
Q1. Given an integer array, convert it into an ArrayList. Remove all even numbers and print the updated list.
What you practice:
Converting array → ArrayList using loops / Arrays.asList
Removing elements while iterating
Understanding wrapper Integer

*/
import java.util.*;
class Task1
{
   public static void main(String x[])
   {
   Scanner sc=new Scanner(System.in);
   int num[]=new int[5];
   for(int i=0;i<num.length;i++)
   {
   System.out.print("ENTER VALUE:");
   num[i]=sc.nextInt();
   }
   ArrayList l1=new ArrayList();
  for(int i=0;i<num.length;i++)
   {
   l1.add(num[i]);
   }
   Iterator i=l1.iterator(); 
   while(i.hasNext())
   { int n=(int)i.next();
   if(n%2==0)
   {
   i.remove();
   }
   }
   
   System.out.print(l1);
   
   }
}