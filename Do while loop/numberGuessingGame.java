/*
**4. Number Guessing Game**

**Description:**

* System generates a random number between 1–100.
* Use a do-while loop to let the user guess the number.
* If guess is too high or low, give a hint and **continue**.
* If the guess is correct, print "You guessed it!" and **break**.

---
*/
import java.util.*;
class numberGuessingGame
{ public static void main(String x[])
   {  Scanner sc=new Scanner(System.in);
      Random rd=new Random();
      do{ int num=rd.nextInt(100);
      System.out.println("Generated number:"+num);
      System.out.print("Enter Number:");
      int num2=sc.nextInt();
     if(num==num2)
        {
        System.out.print( "You guessed it!");
         break;
        }else{
           System.out.println( "guess is too close");
           continue;
             }
     }while(true);
   
  }
 
}