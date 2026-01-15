//Q17. Write a java program to find all  of a number.
import java.util.*;
class findfactors
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter A Number :");
int num=sc.nextInt();

for(int i=1;i<=num;i++)
  { if(num%i==0)
    { System.out.println("Factor Is:"+i);
    }
  }
 }
}