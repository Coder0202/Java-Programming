import java.util.*;
class chechTwoIntegerIsEqual
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter First Number:");
int A=sc.nextInt();
System.out.print("Enter Second Number:");
int B=sc.nextInt();

String str = A==B?"Integer Is Equal":"Integer Is Not Equal";

System.out.println(str);

}
}