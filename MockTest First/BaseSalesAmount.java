//Q6. Calculate commission based on sales amount: 
//• Input: Sales amount 
//• Logic: 
//o Sales < 5000 → 2% commission 
//o Sales 5000–10000 → 5% commission 
//o Sales > 10000 → 10% commission 
//• Output: Display commission amount. 

import java.util.*;
class BaseSalesAmount
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter sales :");
int sales=sc.nextInt();
float comi=0;
if(sales < 5000 )
{
    comi=sales*0.2;
System.out.print("commission :"+comi);
}
else if(sales<5000&&sales<=10000)
{
 comi=sales*0.5;
System.out.print("commission :"+comi);
}
else if(sales>10000)
{
 comi=sales*0.10;
System.out.print("commission :"+comi);
}
else
{
System.out.print("Invalid");

}

}
}
