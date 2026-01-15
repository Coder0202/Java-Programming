class PerStudent
{
public static void main(String x[])
{
double PER;
double Add;
double Math= Float.parseFloat(x[0]);
double Marathi= Float.parseFloat(x[1]);
double Hindi= Float.parseFloat(x[2]);
double English= Float.parseFloat(x[3]);
double SCi= Float.parseFloat(x[4]);

Add=(Math+Marathi+Hindi+English+SCi);
System.out.println("Sum of All Subject :"+Add);

PER=(Add/500)*100;
System.out.println("Percentage of All Subject :"+PER);



}
}