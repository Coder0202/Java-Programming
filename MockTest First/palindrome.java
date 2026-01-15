// Q4. Write a java program to check whether number is palindrome or not palindrome using   
//ternary operators.  
import java.util.*;
class palindrome
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter NUmber:");
int num=sc.nextInt();
int sum=0;
int temp=num;
sum=sum+(num%10)*100;
num=num/10;
sum=sum+(num%10)*10;
num=num/10;
sum=sum+(num%10)*1;
num=num/10;
String str=(sum==temp)?"palindrome":"not palindrome";
System.out.print(str);
}
}

