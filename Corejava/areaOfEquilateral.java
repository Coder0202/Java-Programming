import java.util.*;
class areaOfEquilateral
{
public static void main(String x[])
{
Scanner sc =new Scanner(System.in);
System.out.print("Enter Value of Side:");
int side=sc.nextInt();
double AreaTri= (Math.sqrt(3)/4)*side*side;
System.out.print("Area Is:"+AreaTri);
}
}