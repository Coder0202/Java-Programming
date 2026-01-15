//Write a program to calculate the factorial of a given number using recursion.
import java.util.*;
class factorial2
{
 static int factor(int n)
{ int f=1;
 if(n==0||n==1)
  {
   return 1;
  }
  else
  {
    return n*factor(n-1);
  }
}
public static void main(String x[])
{ Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
System.out.print(factor(n));
}

}