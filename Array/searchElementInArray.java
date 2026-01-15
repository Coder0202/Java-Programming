//Q6. Write a java program to search element in array , its element found or not.
import java.util.*;
class searchElementInArray
{ public static void main(String x[])
 {  Scanner sc=new Scanner(System.in);
   int a[]=new int[5];
   System.out.println("Enter Elment Of Array");
    for(int i=0;i<a.length;i++)
     {
       a[i]=sc.nextInt();
     }
  System.out.print("Enter search element in array");
  int num=sc.nextInt();
 boolean flag=false;
  for(int i=0;i<a.length;i++)
     {
       if(num==a[i])
         {
      flag=true;
         break;
         }
     }
 if(flag){     System.out.println("Number is in Array");}else{     System.out.println("Number not is in Array");}
 }
}  