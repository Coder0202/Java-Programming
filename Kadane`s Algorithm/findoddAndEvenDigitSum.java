/* Q1. Task: For a number n, calculate: 
   Sum of digits at even places (from right) 
   Sum of digits at odd places (from right) 
   Finally print the difference of these sums. 
   Example: n = 572631 → even places sum = 7+6+1 = 14,  
odd places sum = 5+2+3 = 10 → difference = 4.*/
import java.util.*;
class findoddAndEvenDigitSum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
    System.out.print("Enter Number:");
    int num=sc.nextInt();
    
    int pos=0;
    int evenSum=0,oddSum=0;
    while(num!=0)
    {   int n=num%10;
        if(pos%2==0)
        {
          evenSum+= n; 
        }else{
           oddSum+=n; 
        }
        num=num/10;
        pos++;
    }
    System.out.println("Even Sum :"+evenSum);
    System.out.println("Odd Sum:"+oddSum);
    System.out.println("Difference:"+(evenSum-oddSum));
    }
}