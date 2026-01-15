//Q12. Write a java program to calculate the product of digits of a number.
import java.util.*;
class productOfDigits
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
int num=sc.nextInt();
int rem=1;
int pro=1;
while(num>0)
{
rem=num%10;
pro=pro*rem;
num=num/10;
}
System.out.print(pro);
}
}