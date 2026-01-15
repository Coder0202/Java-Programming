import java.util.*;
class neonNumber
{
public static void main(String c[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter A Number");
int number=sc.nextInt();
int Square=number*number;
System.out.println("Square Is :"+Square);

int last=Square%10;
int first=Square/10;
String str=(first+last==number)?"Neon":"Not Neon";
System.out.println(str);


}
}