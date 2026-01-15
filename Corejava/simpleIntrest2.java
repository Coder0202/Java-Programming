import java.util.*;
class simpleIntrest2
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
 double SI;
System.out.print("Enter Frist Value ");
 double P=sc.nextDouble();
System.out.print("Enter Second Value ");
 double R=sc.nextDouble();
System.out.print("Enter Third Value ");
 double T=sc.nextDouble();
 SI=(P*R*T)/100;
 System.out.println("Simple Intrest :"+SI);
}
}