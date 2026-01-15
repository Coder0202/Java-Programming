import java.util.*;
class checkLeapYear
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter A Year :");
int Year=sc.nextInt();
if(Year%100==0&&Year%400!==0)
{
System.out.println("Not Leap");


}
else
{
System.out.println("Leap");}
}
}