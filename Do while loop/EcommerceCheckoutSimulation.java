/* **5. E-commerce Checkout Simulation**

**Description:**

* Display a list of items with prices.
* Use a do-while loop to let the user keep adding items to the cart until they type "checkout".
* If they type "skip", use **continue** to skip adding that item.
* On checkout, print the total and exit the loop.

---
*/

import java.util.*;
class EcommerceCheckoutSimulation
{ public static void main(String x[])
  { String In;
 int totalBill=0;
Scanner sc=new Scanner(System.in);
   do{ 
      System.out.println("1.Pendrive=700₹");
      System.out.println("2.SSD=1200₹");
      System.out.println("3.HDD=500₹");
      System.out.println("4.CD=10₹");
      System.out.println("5.Checkout");
        In=sc.next();
      
     switch(In)
     {
      case "1":totalBill+=700;break;
      case "2":totalBill+=1200;break;
      case "3":totalBill+=500;break;
      case "4":totalBill+=10;break;
      case "5":System.out.println("TotalBill:"+totalBill);
               break;
     }
     
     }while(!In.equals("5")); 
  }
 } 
