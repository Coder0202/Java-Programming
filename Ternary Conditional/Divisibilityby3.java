import java.util.*;
class Divisibilityby3
{
public static void main(String c[])
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter A Number:");
           int num=sc.nextInt();

           String str=
           (num%2==0&&num%3==0)?"Even & Div by 3":
           (num%2==0)?"Even":
           (num%3==0)?"Div by 3":
            "None";
            System.out.print(str);
}
}