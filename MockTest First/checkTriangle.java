// Q7. Write a Java program to check whether a triangle is equilateral , isoscale 
//or scalene.  
import java.util.*;
class checkTriangle
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.print("First side:");
int side1=sc.nextInt();
System.out.print("Second side:");
int side2=sc.nextInt();
System.out.print("Third side:");
int side3=sc.nextInt();

if(side1==side2&&side1==side3)
 {
System.out.print("equilateral");
  }
else if(side1!=side2||side1==side3)
 {
System.out.print("isoscale");
  }
else
 {
System.out.print("scalene");
  }
}
}