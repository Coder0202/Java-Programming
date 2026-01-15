import java.util.*;
class Stringrevese
{
    public static void main(String x[])
    { Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
         
        for(int i=s.length()-1;i>=0;i--)
        {
           System.out.print(s.charAt(i));
        }
    }

}