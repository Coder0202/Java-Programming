 import java.util.*;
public class nthPrime {
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter A Number:");
int num=sc.nextInt();
for(int j=1;j<=num;j++){
    int count=0;
for(int i=1;i<=j;i++)
{ if(j%i==0)
     {
        count++;
    }
}
if(count==2) 
System.out.println("prime:"+j);

}
}
}
    

