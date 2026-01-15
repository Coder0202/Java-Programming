import java.util.*;
class multipleBy3or5
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);

int num=sc.nextInt();String str=((num%3==0)&&(num%5==0))?"Multiple by 3or5":"NOT Multiple by 3or5";
System.out.println(str);

}
}