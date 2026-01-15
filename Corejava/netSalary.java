import java.util.*;
class netSalary
{
public static void main(String x[])
{
Scanner sc=new Scanner (System.in);
System.out.print("Enter a Basic Salary:");
double BasicSalary=sc.nextDouble();
System.out.print("Enter a HDR:");
double HDR=sc.nextDouble();
System.out.print("Enter a DA:");
double DA=sc.nextDouble();
System.out.print("Enter a TAX:");
double TAX=sc.nextDouble();
double HDRPER=(HDR/100)*BasicSalary;
double DAPER=(DA/100)*BasicSalary;
double TAXPER=(TAX/100)*BasicSalary;
double NetEn = BasicSalary-(HDRPER+DAPER+TAXPER);
System.out.println("Net Salary of Emplo :"+NetEn);


}
}