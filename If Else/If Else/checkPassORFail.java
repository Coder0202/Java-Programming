//Q18. Given a student’s score, print Pass if it’s 40 or above, otherwise print Fail.

import java.util.*;

class checkPassORFail
{
public static void main (String x[])
{
Scanner sc =new Scanner(System.in);
System.out.print("Enter A Marks");
int Marks=sc.nextInt();
if(Marks>=40)
{
System.out.print("Pass");
}
else
{
System.out.print("Fail");
}
}
}