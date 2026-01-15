//10. Find the Area of a Circle
//Create a class CircleArea with a method findArea that calculates the area given the radius.

import java.util.*;
class CircleArea
{ Scanner sc= new Scanner(System.in);
  double radius;

void setData()
{
System.out.print("Enter Value of A:");
radius=sc.nextDouble();
}
double findArea()
{
return(3.14*(radius*radius));
}
}
class AreaOfCircle
{ public static void main(String x[])
  {
   CircleArea c1=new CircleArea();
   c1.setData();
   double result=c1.findArea();
   System.out .print("Area Of Circle:"+result);
   
  }

}