 class secondsToHoursMinutesAndSeconds 
 
{
public static void main(String x[])
{
double Seconds=Double.parseDouble(x[0]);
double Minutes=Seconds/60;
System.out.print("Minutes:"+Minutes);
double Hours=Minutes/60;
System.out.print("Hours:"+Hours);
double Seconds=Minutes*60;
System.out.print("Seconds:"+Seconds);
}
}
