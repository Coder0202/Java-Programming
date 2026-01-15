class covertDayIntoYear
{
public static void main(String x[])
{
int day=Integer.parseInt(x[0]);
System.out.println("Total Days :"+day);
int year =day/365;
System.out.println("Total Year :"+year);
int weeks=(day%365)/7;
System.out.println("Total Weeks :"+weeks);
int Days=(day%365)%7;
System.out.println("Total Days :"+Days);

}
}