//16. Generate Multiplication Table
//Create a class MultiplicationTable with a method printTable to print the table of a given number.
//Explanation: Explains nested loops and formatted printing.
import java.util.*;
class creatable
{ Scanner sc=new Scanner(System.in); 
int a;
void setdata()
{
System.out.print("Enter Value:");
a=sc.nextInt();
}
void printable()
{
for(int i=1;i<=10;i++)
  {
  System.out.println(a*i);
  }
}
}
class GenerateTable
{ public static void main(String x[])
  { creatable c1=new creatable();
    c1.setdata();
    c1.printable();
     }

}