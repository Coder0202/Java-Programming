import java.util.*;
class AddLastAndFirst
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
int num=sc.nextInt();
int last =num%10;
System.out.println("Last Number Is :"+last);
int First =num/100;
System.out.println("First Number Is:"+First);
System.out.println("Addition of Number:"+(last+First)); 
}
}