//Q37. Check whether the month number is valid and display season.
 
  //  Input: 1 to 12
    //Logic: if-else if to map to Winter/Spring/Summer/Autumn.
   // Output: Season.


import java.util.*;
class checkMounthValid
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter A month: ");
int num=sc.nextInt();
if(num>=1&&num<=3)
{
System.out.println("Winter");
}
else if(num>=4&&num<=6)
{
System.out.println("Spring");
}
else if(num>=7&&num<=9)
{
System.out.println("Summer");
}
else if(num>=10&&num<=12)
{
System.out.println("Autumn");
}

}
} 