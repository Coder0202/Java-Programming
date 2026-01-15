//14. Write a program to create an array of size 10 and find occurrences of every element in the array?
import java.util.*;

class findOccurrences {
    public static void main(String[] args) {

        int a[] = {1,1,3,3,5,5,7,7,8,8};
        boolean visited[] = new boolean[a.length];

        for (int i = 0; i < a.length; i++) {
            if (visited[i]) 
                continue;

            int count = 1;

            for (int j = i + 1; j < a.length; j++) {
                if (a[i] == a[j]) {
                    visited[j] = true;
                    count++;
                }
            }

            System.out.println(a[i] + " occurs " + count + " times");
        }
    }
}