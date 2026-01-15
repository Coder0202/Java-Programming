import java.util.*;
class chechTriangleIsValid
{
public static void main(String x[])
{

Scanner sc =new Scanner(System.in);
System.out.println("Enter A firstSide of Triangle");
int firstSide=sc.nextInt();
System.out.println("Enter A secondSide of Triangle");
int secondSide=sc.nextInt();
System.out.println("Enter A thirdSide of Triangle");
int thirdSide=sc.nextInt();
//int add=firstSide+secondSide;
if((firstSide+secondSide==thirdSide)&&(firstSide+thirdSide>secondSide)&&(secondSide+thirdSide>firstSide)){
System.out.println("Valid");
}else{
System.out.println("InValid");
}
}
}