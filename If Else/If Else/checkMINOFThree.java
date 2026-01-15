//Q16. Write a java program to find a minimum between three numbers.
import java.util.*;

class checkMINOFThree
{
public static void main (String x[])
{
Scanner sc =new Scanner(System.in);
System.out.print("Enter A Number");
int A=sc.nextInt();
System.out.print("Enter B Number");
int B=sc.nextInt();
System.out.print("Enter C Number");
int C=sc.nextInt();

if(A<B&&A<C)
{
System.out.print("A IS Minimun number");
}
else if(B<A&&B<C)
{
System.out.print("B IS Minimun number");
}
else
{
System.out.print("C IS Minimun number");
}
}
}