import java.util.*;
class leapYearOrNot
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter A Year");
int Year=sc.nextInt();
String str=Year%4==0?"Leap Year":"Not Leap year";
System.out.println(str);
}
}