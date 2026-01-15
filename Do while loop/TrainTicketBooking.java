 /* **7. Train Ticket Booking**

**Description:**

* Ask the user to select a seat number.
* If seat is already booked (use a sample booked seat list), **continue** to ask again.
* If the user enters "exit", **break** the loop.
* Use a do-while loop to keep asking until a valid seat is booked.

---
*/
import java.util.*;
class TrainTicketBooking
{ public static void main(String x[])
   {  Scanner sc=new Scanner(System.in);
     
     do{
           System.out.print("Enter Seat Code:");
          String seatNumber=sc.next();
          String A="A12T32";
          if(seatNumber.equals(A))
            {
             System.out.println("Seat IS availble");
             System.out.println("Booked Your Seat");

                break;
    
            }else if(seatNumber.equals("exit"))
             {
               break;
             }else{
                 continue;
                   }
       }while(true);
   }
}