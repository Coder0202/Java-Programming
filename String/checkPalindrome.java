/* Q7. Write a program to check whether a string is palindrome or not.
 Input : madam
 Output : Palindrome
 */
 
 import java.util.*;
class checkPalindrome
{
  public static void main(String x[])
  {
	  Scanner sc=new Scanner(System.in);
     System.out.print("Enter String:");
	 String s=sc.nextLine();
	 String s3=s;
	 char[] ch=s.toCharArray();
	 for(int i=0,j=ch.length-1;i<j;i++,j--)
	 { 
        char temp=ch[i];
		ch[i]=ch[j];
		ch[j]=temp;
		
	 }
	 String s2=new String(ch);
	 
	 if(s3.equals(s2))
	 {
	 System.out.print("Palindrome");
	 }
	 else
	 {
	 System.out.print("Not Palindrome");
	 }
  }
}