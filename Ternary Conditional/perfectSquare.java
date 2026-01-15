import java.util.*;
class perfectSquare
{
public static void main(String e[])
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter a Number :");
int num=sc.nextInt();
String str=Math.sqrt(num)==Math.sqrt(num)?"Perfect Square":"Not Perfect Square";
System.out.println(str);
}
}