/* Q5.Write a menu-driven program using switch and do-while to perform:
Enter product price and quantity, calculate total bill
Apply discount (10% if bill > ₹1000)
Calculate GST on bill amount (18%)
Compare final bill amount with a given value
Exit the program
*/
import java.util.*;
class fifthMenuDriven{
 public static void main(String x[])
 {
 Scanner sc=new Scanner(System.in);
 System.out.println("1.Enter product price and quantity, calculate total bill");
 System.out.println("2.Apply discount (10% if bill > ₹1000)");
 System.out.println("3.Calculate GST on bill amount (18%)");
 System.out.println("4.Compare final bill amount with a given value");
  System.out.println("5.Exit the program");
do{
  System.out.print("Enter Your Choice:");
  int choice =sc.nextInt();
  switch(choice)
       {
        case 1: System.out.print("Enter Product Price:");
                int price=sc.nextInt();
                System.out.print("Enter Product quantity:");
                int quantity=sc.nextInt();
                System.out.println("Quantity:"+quantity);
                System.out.println("totalprice:"+(price+(price*0.5)));
                break;
       case 2:  System.out.print("Enter Price Amount:");
                int am=sc.nextInt();
                if(am>1000)
                  {System.out.println("Discount:"+(am*0.10));}else{System.out.println("Discount:"+(am*0.5));}
                  break;
       case 3:  System.out.print("Enter Price BillAmount:");
                int billAmount=sc.nextInt();
                System.out.println("Gst Bill:"+(billAmount+(billAmount*0.18)));
                 break;
       case 4:  System.out.print("Enter Price finalAmount:");
                int fil=sc.nextInt();
                if(2000<fil)
                  {System.out.println("bill is to big");}else{System.out.println("bill is to lo");}
                  break;         
       case 5: System.exit(0);
               }
  }while(true);

 } 
}