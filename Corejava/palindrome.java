import java.util.*;
class palindrome
{
public static void main(String c[])
{
Scanner sc=new Scanner(System.in);
int sum=0;
int num=sc.nextInt();
int n=num;
sum=sum+(num%10)*100;
num=num/10;
sum=sum+(num%10)*10;
num=num/10;
sum=sum+(num%10)*1;
num=num/10;
String str=(sum==n)?"palindrome":"Not palindrome";
System.out.print(str);


}
}