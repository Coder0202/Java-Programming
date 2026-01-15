class convertCentimeterOrKilometer
{
public static void main(String x[]){
 double cm=Double.parseDouble(x[0]);
 double meter=cm/100;
 System.out.println("Meter Is:"+meter);
 double km=cm/100000;
 System.out.println("Kilometer Is:"+km);
}
}