//Write a function to check if a number is an Armstrong number.

import java.util.Scanner;

class ArmstrongNumber
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a Number:");
        int num=sc.nextInt();
         if (Armstrong(num)) {
            System.out.println("Armstrong");
        } else {
            System.out.println("Not Armstrong");
        }

        
    }
    public static boolean Armstrong (int num)
    {
        int sum=0;
        int temp=num;
        int count=0;
        while (num!=0){
            count++;
            num=num/10;
        } 
        num=temp;
        while(num!=0)
        {
            int r=num%10;
            sum=sum+(int)Math.pow(r, count);
            num=num/10;

        }
        return (sum==temp);
       
    }
}
