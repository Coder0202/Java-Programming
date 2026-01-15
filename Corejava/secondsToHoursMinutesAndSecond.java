class secondsToHoursMinutesAndSecond
{
public static void main(String x[])
{
double Seconds=Double.parseDouble(x[0]);
System.out.println("INPUT Seconds:"+Seconds);
double Minutes=Seconds/60;
System.out.println("Minutes:"+Minutes);
double Hours=Minutes/60;
System.out.println("Hours:"+Hours);
 Seconds =Minutes*60;
System.out.println("Seconds:"+Seconds);
}
}
