class BMI 
{
public static void main(String x[])
{
double weight=Double.parseDouble(x[0]);
double height=Double.parseDouble(x[1]);
double bmi=weight/(height*height);
System.out.println("BMI IS :"+bmi);

}
}