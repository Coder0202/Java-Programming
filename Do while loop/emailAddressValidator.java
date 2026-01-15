 /* **8. Email Address Validator**

**Description:**

* Ask the user for an email address.
* If email doesn’t contain '@', **continue** to ask again.
* If user enters "cancel", **break**.
* Use a do-while loop to validate and accept only proper emails.

---
*/
import java.util.*;
class emailAddressValidator
{ public static void main(String x[])
   {  Scanner sc=new Scanner(System.in);
     
    do{
      System.out.print("Enter Email:");
      String Email=sc.next();
      Boolean A=Email.contains("@");
       if(Email.equals("cancel"))
          {
           break;
          }else if(A.equals(false))
        {
         System.out.println("Invalid Email");
          continue;
        }else{
          System.out.println("valid Email");
           break;
           }
      }while(true);    
   }
}
