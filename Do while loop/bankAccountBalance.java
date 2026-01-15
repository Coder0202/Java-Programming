/* Q1. Problem Statement:
 Write a menu-driven program using do-while and switch-case to perform operations on a bank account balance (initial balance entered by user):
Deposit money.
Withdraw money (only if sufficient balance).
Check current balance.
Exit.
Program should repeatedly allow operations until exit. */


import java.util.*;
class bankAccountBalance
{ public static void main(String x[])
  {
  Scanner sc=new Scanner(System.in);
  int totalBalance=30000;
  System.out.println("1.Deposit money");
  System.out.println("2.Withdraw money ");
  System.out.println("3.Check current balance");
  System.out.println("4.Exit");
  
do{
   System.out.println("Enter Your choice:");
  int choice=sc.nextInt();
 
  switch(choice)
  {
   case 1:  System.out.println("Enter Amount to Deposit");
            int money=sc.nextInt();
            totalBalance+=money;
            System.out.println("Money will be Deposited:"+(money));
            break;
   case 2:System.out.println("Enter Amount to Withdraw");
            int Ac=sc.nextInt();
            if(Ac<totalBalance)
              { 
            System.out.println("Withdraw Successfully remance Balance:"+(totalBalance-Ac));
                  }else{
            System.out.println("Your Balance Is Low");
              }break;
   case 3:System.out.println("current balance is:"+(totalBalance));break;
   case 4:
           System.out.println("Thank you for using our service!"); 
       System.exit(0); break;
           
   }
  }while(true);
  }
}
