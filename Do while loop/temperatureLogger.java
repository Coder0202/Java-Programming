/* **6. Temperature Logger**

**Description:**

* Ask the user to enter daily temperatures.
* Use **continue** if the entered temperature is negative (invalid reading).
* Use **break** if the user enters "stop".
* Keep looping with do-while until break condition.

---*/
import java.util.*;
class temperatureLogger
{
 public static void main(String x[])
 { Scanner sc=new Scanner(System.in);
   System.out.println("Enter Temperatures");
        String temp=sc.next();
        double number=0;
    
    do{ 
          
          if(temp.equals("stop"))
           {        
          break;
           }
         number=Double.parseDouble(temp);
            if(number<=0)
              {
             System.out.println("temperature is negative");
               continue;

               }else{
              System.out.println("temperature is:"+temp);
               break;

                    }
       
     }while(true);
 }
}