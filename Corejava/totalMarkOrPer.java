import java.util.*;
class totalMarkOrPer
{
public static void main(String x[])
{
Scanner sc =new Scanner(System.in);
System.out.println("Enter A value Of Marks");
double Math=sc.nextDouble();
double Marathi=sc.nextDouble();
double Hindi=sc.nextDouble();
double English=sc.nextDouble();
double sci=sc.nextDouble();
double PER=((Math+Marathi+Hindi+English+sci)/500)*100;
System.out.println("Per Is :"+PER);
}
}