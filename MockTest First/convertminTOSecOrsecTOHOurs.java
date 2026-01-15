// Q1. Write a Java program to convert seconds to hours, minutes and seconds.  

import java.util.*;
class convertminTOSecOrsecTOHOurs
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
int sec=sc.nextInt();

int min=sec/60;
int hours=min/60;
System.out.println("Total Hours:"+hours);
sec=min*60;
System.out.print("Total Minutes:"+sec);

}
}