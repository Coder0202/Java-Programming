//2. Implement a Calculator
//Create a class Calculator with methods add, subtract, multiply, and divide for two numbers. Call them from the main method and print results.
//Explanation: Teaches basic arithmetic operations using methods.
import java.util.*;
class Second
{ 
  void Add(int a,int b)
  {
  System.out.println("Addition Is:"+(a+b));
  }
  void modu(int a,int b)
  {
  System.out.println("Module Is:"+(a%b));
  }
  void Milti(int a,int b)
  {
  System.out.println("Mutipletion Is:"+(a*b));
  }
  void div(int a,int b)
  {
  System.out.println("Divide Is:"+(a/b));
  }
}
class Calculator
{ public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
    Second s1=new Second();
   System.out.print("Enter Values Of Numbers:");
    int a=sc.nextInt();
    int b=sc.nextInt();
    s1.Add(a,b);
    s1.modu(a,b);
    s1.Milti(a,b);
    s1.div(a,b);
  
  }

}

