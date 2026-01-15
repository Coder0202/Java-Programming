/* **2. Menu-Driven Calculator**

**Description:**

* Display a menu with 4 operations: Add, Subtract, Multiply, Divide.
* Use a do-while loop to keep showing the menu until the user chooses "Exit".
* Use **continue** to skip calculation if the user enters an invalid choice.
* If the user enters "Exit", **break** the loop.

--- */

import java.util.*;
class menuDrivenCalculator
{
 public static void main(String x[])
 { Scanner sc=new Scanner(System.in);
  do{ System.out.println(" Enter Option Add='+', Subtract='-', Multiply='*', Divide='/',Exit='#'"); 
      char option=sc.next().charAt(0);
      if(option=='#'){
       System.out.print("Program End");
         break;
        }else{

                    switch(option)
          {
           case '+':
                System.out.print("Enter First Number:");
                int a=sc.nextInt();
                System.out.print("Enter second Number:");
                int b=sc.nextInt();
                System.out.println("Additon Of Number:"+(a+b));
                break;
           case '-':
                System.out.print("Enter First Number:");
                int e=sc.nextInt();
                System.out.print("Enter second Number:");
                int g=sc.nextInt();
                System.out.println("Subtract Of Number:"+(e-g));
                break;
           case '*':
                System.out.print("Enter First Number:");
                int p=sc.nextInt();
                System.out.print("Enter second Number:");
                int r=sc.nextInt();
                System.out.println("Multiply Of Number:"+(p*r));
                break;
          case '/':
                System.out.print("Enter First Number:");
                int E=sc.nextInt();
                System.out.print("Enter second Number:");
                int R=sc.nextInt();
                System.out.println("Divide Of Number:"+(E/R));
                break;
          default:
             break;
          
            }
      }
    }while(true);
  }
}