import java.util.*;
public class computeSumOfInteger
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter A Number:");
int num=sc.nextInt();
int A=num/100;
int b=(num/10)%10;
int c=num%10;
int Sum=A+b+c;
System.out.println("Sum Is :"+Sum);
}
}