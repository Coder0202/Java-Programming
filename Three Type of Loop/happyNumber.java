import java.util.Scanner;

class happyNumber
{
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter Number:");
        int a=sc.nextInt();
        int num=a;
      while(num!=1&&num!=4){
         int sum=0;
        while(num!=0)
        {
         int r=num%10;
        sum=sum+(r*r);
        num=num/10;
        }
        num=sum;
            }
            if(num==1)
            System.out.println("Happy Number");
            else
            System.out.println("Not Happy Number");
    }
}