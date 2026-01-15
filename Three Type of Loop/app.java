import java.util.Scanner;

class StringPalindrome
{
    public static void main(String x[])
    { Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
         boolean flag=false;
        for(int i=0;i<s.length();i++)
        {
            if(s.charAt(i)==s.charAt(s.length()-1-i))
            {
                flag=true;
                break;
            }
            
        }
        if(flag)
        {
            System.out.print("Palindrome");
        }
        else
        {   
       System.out.println("Not palindrome");   
            }
        
    }
}