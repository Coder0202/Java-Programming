//9. Convert Celsius to Fahrenheit
//Create a class TemperatureConverter with a method convertToFahrenheit that converts a Celsius value to Fahrenheit.
//Explanation: Demonstrates unit conversion logic.

import java.util.*;
class Converter
{ Scanner sc=new Scanner(System.in);
  int Celsius;
 void setData()
 {
  System.out.print("Enter Value Of Celsius:");
  Celsius=sc.nextInt();
 }
 void convertToFahrenheit()
 {
   System.out.print("Fahrenheit Is :"+((Celsius*9/5)+32));
 }
}
class Convert
{
 public static void main(String x[])
 { Converter c1=new Converter();
   c1.setData();
   c1.convertToFahrenheit();
    

 } 
}
