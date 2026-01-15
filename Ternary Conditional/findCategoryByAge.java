import java.util.*;
class findCategoryByAge
{
public static void main(String c[])
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter A Age:");
int age=sc.nextInt();
String str=age>=13&&age<=19?"Teen Age":age>=20&&age<=59?"Adult ":age>60?"Senior ":"Enter correct";
System.out.print(str);
}
}