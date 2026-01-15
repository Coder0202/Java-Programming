/* **9. Restaurant Ordering System**

**Description:**

* Show menu items and let user order.
* If they choose "skip", **continue** to next iteration without adding to order.
* If "done" is entered, **break** and print final bill.
* Implement using a do-while loop.

---
*/
import java.util.*;
class restaurantOrderingSystem
{ public static void main(String x[])
   {  Scanner sc=new Scanner(System.in);
      String In;
     int Bill=0;
   do{ 
      System.out.println("1.Burger=150₹");
      System.out.println("2.Pizza=120₹");
      System.out.println("3.MOmo=50₹");
      System.out.println("4.Sofidrinke=20₹");
      System.out.println("5.finalbill");
        In=sc.next();
      
     switch(In)
     {
      case "1":Bill+=700;break;
      case "2":Bill+=1200;break;
      case "3":Bill+=500;break;
      case "4":Bill+=10;break;
      case "5":System.out.println("TotalBill:"+Bill);
               break;
     }
     
     }while(!In.equals("5")); 

   }
}