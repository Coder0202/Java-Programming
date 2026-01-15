//Q2. Write a java program swap two number without using third variable. 
import java.util.*;
class SwapUsingwithoutThird
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter Number:");
int a=sc.nextInt();
System.out.print("Enter Number:");
int b=sc.nextInt();
a=a+b;
b=a-b;
a=a-b;
System.out.print("Enter First A:"+a);
System.out.print("Enter Second B:"+b);


}
}
