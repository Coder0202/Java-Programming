//9.Write a C program to print a multiplication table of any number.
import java.util.*;
class printable
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
int i=1;
int tap=1;
int n=sc.nextInt();
while(i<=10)
{
tap=n*i;
System.out.println(tap);
i++;

}

}
}