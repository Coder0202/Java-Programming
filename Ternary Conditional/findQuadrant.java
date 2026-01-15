import java.util.*;
class findQuadrant
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
System.out.println("********Enter A Number In Positive or Negetive form not zero*********");
System.out.print("Enter Value Of x");
int x=sc.nextInt();
System.out.print("Enter Value Of y");
int y=sc.nextInt();

String str= x>0&&y>0?"Quadrant 1":
            x<0&&y>0?"Quadrant 2":
            x<0&&y<0?"Quadrant 3":
            x>0&&y<0?"Quadrant 4":
            "Not Correct";
System.out.println(str);

}
}