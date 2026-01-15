//Q14. Write a java program to check whether a number is palindrome or not.
import java.util.*;
class palindrome
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter A Value:");
int num=sc.nextInt();
int rev=0;
int rem=1;
int temp=num;
while(num!=0)
{
rem=num%10;
rev=rev*10+rem;
num=num/10;
}
String str=(temp==rev)?"palindrome":"not palindrome";
System.out.print(str);
}
}