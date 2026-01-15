class compoundIntrest
{
public static void main(String x[])
{
double Value;
int n=1;
double P=Double.parseDouble(x[0]);
double rate =Double.parseDouble(x[1]);
double year=Double.parseDouble(x[2]);
Value = P*(1+rate/n)*n*year;
System.out.println("Compound Intrest :"+Value);
}
}