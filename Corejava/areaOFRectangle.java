import java.util.*;
class areaOfRectangle
{
public static void main(String c[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter A Value Of Length");
int length=sc.nextInt();
System.out.println("Enter A Value Of Breadth");
int breadth=sc.nextInt();
double area=length*breadth;
System.out.println("Area of Rectangle :"+area);
}
}