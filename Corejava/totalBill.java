class totalBill
{
public static void main(String x[])
{
 double billAmount=Double.parseDouble(x[0]);
 double disPer=Double.parseDouble(x[1]);
 double taxPer=Double.parseDouble(x[2]);
 double disamount=(disPer/100)*100;
 double priceAfterDis=billAmount-disamount;
 double taxAmount=(taxPer/100)*priceAfterDis;
        taxAmount=(taxPer/100)*priceAfterDis;
 double totalAmount=priceAfterDis+taxAmount;
System.out.print("Total Amount is :"+totalAmount);

 

}
}