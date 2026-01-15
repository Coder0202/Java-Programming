//Q1. Write a java program to take input from array of size 5 and display it
import java.util.*;
class displayArray{
 public static void main(String x[]){
 Scanner sc=new Scanner(System.in);
 int a[]=new int[5];
System.out.print("Input all Elment:");
 for(int i=0;i<a.length;i++)
    {
    a[i]=sc.nextInt();
    } 
System.out.println("Display all Elment:");
for(int i=0;i<a.length;i++)
    {
     System.out.println("All Element:"+a[i]);
    } 

 }
}