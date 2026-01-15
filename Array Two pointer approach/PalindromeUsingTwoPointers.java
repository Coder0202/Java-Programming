//Check Palindrome Using Two Pointers
//Check if a string is a palindrome using the two-pointer approach.

import java.util.*;
class PalindromeUsingTwoPointers
{ public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
    int a[]=new int[5];
  System.out.println("Enter Array Element");
  for(int i=0;i<a.length;i++)
   {
   a[i]=sc.nextInt();
   }
   Boolean flag=true;
  //Display Palindrome or not
  for(int i=0,j=a.length-1;i<j;i++,j--)
     { if(a[i]!=a[j])
         {
          flag=false;
           break;          
          } 
      }
   if(flag)
    System.out.print("Palindrome");  
    else
    System.out.print("Not Palindrome");  
    }
}