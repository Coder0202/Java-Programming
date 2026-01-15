//Q39. Write a java program to find LCM of two numbers.
import java.util.*;
class findLCM
{
public static void main(String x[])
     {
   Scanner sc=new Scanner(System.in);
   System.out.print("Enter a First Number");
   int num1=sc.nextInt();
   System.out.print("Enter a Second Number");
   int num2=sc.nextInt();

   int lcm=num1>num2?num1:num2;
   while(lcm!=0)
        {
        if(lcm%num1==0&&lcm%num2==0)
          {
         System.out.print(lcm);
         break;
          }
       lcm++;
        }
     }
}