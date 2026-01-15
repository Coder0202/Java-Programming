import java.util.*;
class findEligibleToVoteOrNot
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter Age:");
int Age=sc.nextInt();
String str=Age>=18?"Eligible to Vote":Age<=18?"Teenage":"Not Correct";
System.out.println(str);

}
}