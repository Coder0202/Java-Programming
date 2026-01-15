//3. Compare Two Numbers
//Create a class NumberComparison with a method compare that checks if two numbers are equal, greater, or less.
//Explanation: Introduces conditional statements in a method.
import java.util.*;
class Comparison
{
int s,y;
void setData(int a,int b)
 {
  s=a;
  y=b;
 }
void getdata()
 {
  if(s>y)
  System.out.print("A is Greatr");
 else if(s==y)
  System.out.print("Equal");
 else
  System.out.print("B is Greatr");
 }
}
class CompareTwoNumber
{
public static void main(String x[])
 { Scanner sc=new Scanner(System.in);
 Comparison c1=new Comparison();
 System.out.print("Enter Value Of Two Number:");
 int a=sc.nextInt();
 int b=sc.nextInt();  
  c1.setData(a,b);
  c1.getdata();
 
 }
}