/*
Q1. Write a Java program to store 5 integers in a Vector.
 Print only the even numbers using a loop.
Vector creation
Adding elements
Logical condition: num % 2 == 0
*/
import java.util.*;
class VectorEven
{
 public static void main(String x[])
{
  Scanner sc=new Scanner(System.in);
  Vector v=new Vector();
  for(int i=0;i<5;i++)
  {
   System.out.print("Enter Value:");
   int value=sc.nextInt();

   v.add(value);
  }
Iterator i = v.iterator();

while(i.hasNext())
{
Object obj=i.next();
int num=(int)obj;
if(num%2==0)
{
System.out.println("Even Number\n"+num);
} 
}  
}
}