import java.util.*;
class checkProfitOrLoss
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter A Cost Price :");
int costPrice=sc.nextInt();
System.out.println("Enter A Selling Price :");
int SellPrice=sc.nextInt();
if(SellPrice>=costPrice)
{
System.out.println("Profit");
}
else
{
System.out.println("Loss");
}
}
}