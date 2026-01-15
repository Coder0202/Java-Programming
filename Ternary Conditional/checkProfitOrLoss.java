import java.util.*;
class checkProfitOrLoss
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter A cost price");
int costPrice=sc.nextInt();
System.out.println("Enter A selling price");
int sellingPrice=sc.nextInt();

if(costPrice<=sellingPrice)
{
System.out.println("Profit");
}
else
{
System.out.println("loss");
}

}
}