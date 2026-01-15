import java.util.*;
class printStarpattern
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
for(int i=1;i<=5;i++)
{
for(int j=1;j<=5;j++)
{
if(i==j||j==6-i)
{
System.out.print(" ");
}else
{
System.out.print("*");

}
}
System.out.println("");
}
}
}