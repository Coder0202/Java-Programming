//Q9. Create a Java program to simulate a simple calculator using a switch case. 
//It should take two numbers and an operator (+, -, *, /, %) as input and perform 
//the corresponding operation.
import java.util.*;
class simpleCalculator
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter First Number");
int FirstNum1=sc.nextInt();
System.out.print("Enter Your Choice ADD,SUB,MUL,DIV,MOd");
int choice=sc.nextInt();
System.out.print("Enter Second Number");
int SecondNum2=sc.nextInt();
switch(choice)
{
case 1:
   int Add= FirstNum1+SecondNum2;
   System.out.print("Addition:"+Add);
  break;
case 2:
   int Sub= FirstNum1-SecondNum2;
   System.out.print("Subtraction:"+Sub);
  break;
case 3:
   int Mul= FirstNum1*SecondNum2;
   System.out.print("Multiply:"+Mul);
  break;
case 4:
   int Div= FirstNum1/SecondNum2;
   System.out.print("Division:"+Div);
  break;
case 5:
   int Mod= FirstNum1%SecondNum2;
   System.out.print("Modulo:"+Mod);
  break;
default:
     System.out.print("Invalid");
   break;
}
}
}