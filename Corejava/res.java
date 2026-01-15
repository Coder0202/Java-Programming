class res
{
public static void main(String x[])
{
 int sum=0;
 int num=Integer.parseInt(x[0]);
 sum=sum+(num%10)*100;
 num=num/10;
 sum=sum+(num%10)*10;
 num=num/10;
 sum=sum+(num%10)*1;
 num=num/10;
 System.out.println(sum);
}
}