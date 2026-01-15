//Q42. Write a Java program to print all automorphic numbers between 1 and n. An automorphic number’s square ends with the number itself (e.g., 5² = 25).
 //Explanation:
 //Use loop to check square and a while loop to match last digits.

import java.util.*;
class automorphicNumber
{
public static void main(String x[])
        {
     Scanner sc=new Scanner(System.in);
     System.out.print("Enter a Number");
     int num=sc.nextInt();
     for(int i=1;i<=num;i++)
           {
         int temp=i;
            int rev=1;
               while(temp!=0)
                    {
                      temp=i*i;
                    rev=temp%10;
                         if(rev==i)
                               {
                             System.out.println("automorphic number:"+i);
                                
                                }
                              
                        else
                           {
                      System.out.println("Not automorphic number:"+i);
                            }
                      temp=temp/10;
                      break;
                    }


            }
        }
}
 