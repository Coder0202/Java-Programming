/* **3. Password Strength Checker**

**Description:**

* Ask the user to enter a password in a do-while loop.
* If the password length is less than 6 characters, display a message and **continue** to re-ask.
* If the password is "quit", stop asking (**break**).
* Otherwise, print "Password accepted" and exit.

---*/
import java.util.*;
class PasswordStrengthChecker
{
public static void main (String x[])
  {
   Scanner sc=new Scanner(System.in);
   int count=0;
  do{
     System.out.print("Enter Password:");
     String pass=sc.next();
     
     if(pass.equals("quit"))
      {
       System.out.print( "Password accepted");
       break;
       }
      else if(pass.length()<6)
      { 
        System.out.println("Short Password Enter Long");
        continue;
         
       }else
     { 
        System.out.print( "Password accepted");
        break;
         
       }
    
    
    }while(true);
  }
}
