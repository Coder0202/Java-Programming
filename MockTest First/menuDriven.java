//Q10. Write a menu-driven program in java using switch case. 
  //          1. input any alphabet and check whether it is vowel or consonant. 
    //        2.Find the max number using 3 numbers. 
 //3. input any number & check number is divisible by 5 & 11.

import java.util.*
class menuDriven
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter Your Choice 1.checkvowel,findMax3,3.divisible By 5or11");
int choice=sc.nextInt();
switch(choice)
{
case 1:
System.out.print("Enter alphabet");
char ch=sc.next().charAt(0);
 if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U')
 {
   System.out.print("vowel");
  }
else
{
System.out.print("Not vowel");
}
   break;
case 2:
   System.out.print("Enter Number:");
    int num1=sc.nextInt();
  System.out.print("Enter Number:");
    int num2=sc.nextInt();

  System.out.print("Enter Number:");
    int num3=sc.nextInt();
if(num1>num2&&num1>num3)
{
  System.out.print("Max num1");

}
else if(num2>num1&&num2>num3)
{
  System.out.print("Max num2");

}
else
{
  System.out.print("Max num3");

}
  break;

case 3:
 System.out.print("Enter Number:");
    int num1=sc.nextInt();
if(num1%5==0&&num1%11==0)
{
System.out.print("divisible by 5 & 11");

}
else
{
System.out.print("Not divisible by 5 & 11");
}
break;


   default:
     System.out.print("Invalid");
   break;
}

}
}
