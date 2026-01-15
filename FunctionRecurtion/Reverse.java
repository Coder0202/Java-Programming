import java.util.Scanner;

public class Reverse 
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Number:");
        int no=sc.nextInt();
        RevShow(no,0);
        
    }
    public static void RevShow(int no,int r) {
        if(no!=0)
        {
            int rev=no%10;
            r=r*10+rev;
            no=no/10;
          RevShow(no,r);
        }
        else
        {
          System.out.println(r);
        }
        
    }
}
