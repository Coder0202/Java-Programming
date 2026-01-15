/* **1. ATM PIN Validation**

**Description:**
Write a program that:

* Asks the user for a 4-digit ATM PIN.
* Gives **max 3 attempts** to enter the correct PIN using a do-while loop.
* If the PIN is correct, print "Access Granted" and **break** the loop.
* If attempts are over, print "Card Blocked".

---
*/

import java.util.*;
class atmPinValidation
{ public static void main(String x[])
  {
   Scanner sc=new Scanner(System.in);
   
   int UserPin=1122;
   int count=1;
   do 
     {
	System.out.println("enter the correct PIN");
        int Pin=sc.nextInt();
         if(Pin==UserPin)
         {
          System.out.println("Access Granted");
           break;
              
         }
        else
        {
            count++;
           } 
     }while(count<=3);
   if(count>3)
  {
      System.out.println("Blocked");
  }  
    
  }
}