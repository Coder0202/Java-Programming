import java.util.*;

public class tableUsingFunctionRecursion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number:");
        int b = sc.nextInt(); 
        show(1, b);           
    }

    public static void show(int x, int b) {
        if (x > 10) {
            System.out.println("");
        } else {
            int c=x*b;
            System.out.println(x+"*"+b+"="+c);
            show(x + 1, b);
        }
    }
}
