import java.util.*;
class quotientAndRemainder
{
Scanner sc=new Scanner(System.in);
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter A dividend ");
int dividend = sc.nextInt();
System.out.println("Enter A divisor ");
int divisor  = sc.nextInt();
int Quotient = dividend/divisor;
int Remainder =dividend%divisor;
System.out.println("Dividend :"+dividend);
System.out.println("divisor :"+divisor);
System.out.println("Quotient :"+Quotient);
System.out.println("Remainder :"+Remainder);

}
}