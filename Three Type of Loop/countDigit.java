//10.Write a C program to count the number of digits in a number.
import java.util.*;
class countDigit
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter A Number:");
int no=sc.nextInt();
int count=0;
while(no!=0)
{
++count;
no=no/10;
}
System.out.println("Count Of Number:"+count);
}
}