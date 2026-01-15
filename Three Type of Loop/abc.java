import java.util.*;
class abc
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
int no=sc.nextInt();
Boolean flag=false;
int rem=0;
int i=0;
while(i<=no)
{
rem=no%10;
no=no/10;
if(rem==0)
{ 
  System.out.print(rem);
}
}
}
}