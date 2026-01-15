//Q10.Write a java program to check array is palindrome or not.
import java.util.*;
class findpalindromeArray
{ public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
    int a[]=new int[5];
    System.out.print("Enter Array element:");
    for(int i=0;i<a.length;i++)
       { 
         a[i]=sc.nextInt();
        
       } 
    for(int i=0;i<a.length;i++)
       { System.out.print(+a[i]+"  ");
        }
    
        boolean flag = true;
        for (int i = 0; i < a.length / 2; i++) {
            if (a[i] != a[a.length - 1 -i]) {
                flag = false;
                break;
            }
        }
         System.out.println("");
        if (flag) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
      }

}