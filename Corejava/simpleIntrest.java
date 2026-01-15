class simpleIntrest
{
public static void main(String x[])
{
 double SI;
 double P=Double.parseDouble(x[0]);
 double R=Double.parseDouble(x[1]);
 double T=Double.parseDouble(x[2]);
 SI=(P*R*T)/100;
 System.out.println("Simple Intrest :"+SI);
}
}