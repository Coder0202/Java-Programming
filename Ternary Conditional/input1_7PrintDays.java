import java.util.*;
class input1_7PrintDays
{
public static void main(String c[])
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter A Days:");
           int Day=sc.nextInt();

           String str=
           (Day==1)?"Monday":
           (Day==2)?"Tuesday":
           (Day==3)?"Wednwsday":
           (Day==4)?"Thursday":
           (Day==5)?"Friday":
           (Day==6)?"Saturday":
           (Day==7)?"Sunday":
           "Enter 1To7 only";
            
             System.out.print(str);
}
}