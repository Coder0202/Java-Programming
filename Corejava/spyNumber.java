import java.util.*;
class spyNumber
{
public static void main(String c[])
{
Scanner sc=new Scanner(System.in);
int sum=0,rem=1,add=0;
int num=sc.nextInt();

 
 sum=sum+(num%10)*100;
 rem=sum*rem;
 add=sum+add;
 num=num/10;

 sum=sum+(num%10)*10;
 rem=sum*rem;
 add=sum+add;
 num=num/10;

 sum=sum+(num%10)*1;
 rem=sum*rem;
 add=sum+add;
 num=num/10;

String str=(rem==add)?"Spy Number":"NOT SPY NUMBER";
System.out.print(str);

}
}