//Q6. Write a java program to Check If a Number Is a Spy Number or Not spy number using function recursion. 

import java.util.*;
public class spy {

    static int sum(int n) {
        if (n == 0) 
        return 0;
        int a= (n % 10) + sum(n/10);
        return a;
    }

    static int product(int n) {
        if (n == 0) return 1;
        int pro=(n%10) * product(n/10);
        return pro; 
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int number = sc.nextInt();

        if (sum(number) == product(number)) {
            System.out.println(number + " is a Spy Number.");
        } else {
            System.out.println(number + " is NOT a Spy Number.");
        }
    }
}
