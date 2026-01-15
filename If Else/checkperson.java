//Q35. Check if a person is a child, teenager, adult, or senior based on age.
 
  //  Input: Age
    //Logic: if-else if
    //Output: Age category.

import java.util.*;
class checkperson
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.print("Eneter A Age :");
int Age=sc.nextInt();
if(Age<13)
{
System.out.print("Child");
}
else if(Age>14&&Age<=17)
{
System.out.print("teenager");
}
else if(Age>18&&Age<40)
{
System.out.print("adult");
}
else
{
System.out.print("senior");

}

}
}