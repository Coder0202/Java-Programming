/* Q4. Write a menu-driven program using switch and do-while to perform operations on a single number:
Count the number of digits
Count how many digits are even
Find the product of all odd digits
Check if the number is an Armstrong number
Exit the program
*/
import java.util.*;
class menuDrive4{
 public static void main(String x[])
 { Scanner sc=new Scanner(System.in);
   System.out.println("1.Count the number of digits.");
   System.out.println("2.Count how many digits are even.");
   System.out.println("3.Find the product of all odd digits.");
   System.out.println("4.Exit the program.");

   do{
        System.out.println("Enter Your Choice:");
        int Choice=sc.nextInt();
switch(Choice){
        case 1:int count=0;
               System.out.println("Enter Your Number:");
               int num=sc.nextInt();

               while(num!=0){
                int last=num%10;
                count++;
                num=num/10;      
                     }
         System.out.println("Number Of Digit:"+count);
            break;
        case 2:int count1=0;
               System.out.println("Enter Your Number:");
               int num1=sc.nextInt();

               while(num1!=0){
                int last=num1%10;
                if(num1%2==0){
                count1++;
                 }
                num1=num1/10;      
                     }
         System.out.println("Number Of Even:"+count1);
            break;
      case 3:int count2=0;
               System.out.println("Enter Your Number:");
               int num2=sc.nextInt();

               while(num2!=0){
                int last=num2%10;
                if(num2%2!=0){
                count2++;
                 }
                num2=num2/10;      
                     }
         System.out.println("Number Of odd:"+count2);
            break;
      case 4: System.exit(0);
            break;

        }
     }while(true);
 
 }
}