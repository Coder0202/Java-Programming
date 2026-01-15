 //Q40. Classify temperature reading:
 
//Input: Temperature in Celsius
//Logic:
//<0 → Freezing
//0–20 → Cold
//21–35 → Warm
//35 → Hot
//Output: Display weather type.

import java.util.*;
class checkTemperatureReading
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter A Temperature:");
int Temp=sc.nextInt();
if(Temp<0)
{
System.out.print("Freezing");
}
else if(Temp>=0&&Temp<=20)
{
System.out.print("Cold");
}
else if(Temp>=21&&Temp<=35)
{
System.out.print("Warm");
}
else
{
System.out.print("Hot");
}


}
}