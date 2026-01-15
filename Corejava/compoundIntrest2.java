import java.util.*;
class compoundIntrest2
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);

int n=1;
System.out.print("Enter Frist Value ");

double P=sc.nextDouble();
System.out.print("Enter Second Value ");

double rate =sc.nextDouble();
System.out.print("Enter Third Value ");

double year=sc.nextDouble();
double Value = P*(1+rate/n)*n*year;
System.out.println("Compound Intrest :"+Value);
}
}