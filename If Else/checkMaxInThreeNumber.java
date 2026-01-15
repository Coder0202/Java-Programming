import java.util.*;
class checkMaxInThreeNumber
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter A First Number");
int A=sc.nextInt();
System.out.print("Enter B Second Number");
int B=sc.nextInt();
System.out.print("Enter C Third Number");
int C=sc.nextInt();
if(A>=B&&A>=C)
{
System.out.print("A is Max Number");
}
else if(B>=A&&B>=C)
{
System.out.print("B is Max Number");
}
else
{
System.out.print("c is Max Number");
}
}
}