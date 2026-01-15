import java.util.Scanner;

class duckNumber
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Number:");
        int no=sc.nextInt();
        showDuck(no);
        
    }
    public static void showDuck(int no) 
    {
        if(no!=0)
         {
            int rev=no%10;
            no=no/10;
            if (rev==0) {
                System.out.println("Duck Number");  
            }else{System.out.println("Not Duck Number");}
            showDuck(no);
         }else{
            System.out.println("");
         }
        
    }
}