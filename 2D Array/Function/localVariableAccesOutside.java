import java.util.Scanner;

class localVariableAccesOutside
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Value of A:");
        int a=sc.nextInt();
        getData(a);
    }
    public static void getData(int a) {
        int c=26;
        System.out.println(a*c);
        
    }
}