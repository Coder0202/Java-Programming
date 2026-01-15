import java.util.*;
class DivisbleBy5Or11
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
int num=sc.nextInt();
if(num%5==0&&num%11==0)
{
System.out.println("Number Is Divisible By Both");
}
else
{
System.out.println("Number Is not Divisible By Both");
}
}
}