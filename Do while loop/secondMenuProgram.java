/* Q2.Problem Statement:
 Write a menu-driven program using do-while and switch-case to:
Check if a number is prime.
Find the sum of digits of a number.
Reverse a number.
Exit.
Perform operations repeatedly until the user selects exit. */

import java.util.*;
class secondMenuProgram
{ public static void main(String x[])
  {
   Scanner sc=new Scanner(System.in);
   System.out.println("1.Check if a number is prime.");
   System.out.println("2.Find the sum of digits of a number. ");
   System.out.println("3.Reverse a number.");
   System.out.println("4.Exit");
   do{
        System.out.println("Enter Your Choice:");
        int Choice=sc.nextInt();
     switch(Choice){
  
            case 1:System.out.println("Enter Number:");
                   int num=sc.nextInt();
                   int count=0;
                   for(int i=1;i<=num;i++)
                      { 
                        if(num%i==0)
                          {count++;}
                         }
                       String str=(count==2)?"prime":"not prime";
                       System.out.println(str);
                       break;
           case 2:System.out.println("Enter Number:");
                   int num2=sc.nextInt();
                   int last=0,sum=0;
                  while(num2!=0)
                      {
                       last=num2%10;
                       sum+=last;
                       num2=num2/10;
                      }
                    System.out.println("sum :"+sum);
                      break;
          case 3:System.out.println("Enter Number:");
                   int num3=sc.nextInt();
                   int rev=0,rem=1;
                  while(num3!=0)
                      {
                      rem=num3%10;
                      rev=rev*10+rem;
                      num3=num3/10;
                      }
                    System.out.println("Revese Is:"+rev);
                      break;
         case 4: System.exit(0);
                 break;


                   }
     }while(true);
   
  }
}
