//Q28. Write a java program to Check Number Is Spy Number or Not.
//Example : A number is said to be a Spy number if the sum of all the digits is equal to the product of all digits.
 //	Input : 1412
//	Output : Spy Number
//	Explanation :
//	sum = (1 + 4 + 1 + 2) = 8
//	product = (1 * 4 * 1 * 2) = 8
//	since, sum == product == 8


import java.util.*;
class spyNumberLoop
{
public static void main(String x[])
{
Scanner sc =new Scanner(System.in);
System.out.print("Enter A number:");
int num=sc.nextInt();
int Sum=0,product=1;
while(num!=0)
{
int sum1=(num%10);
num=num/10;
int sum2=(num%10);
num=num/10;
int sum3=(num%10);
num=num/10;
Sum=sum1+sum2+sum3;
product=sum1*sum2*sum3;
String str=(Sum==product)?"spy Number":"spy not Number";
System.out.print(str);
}
}}