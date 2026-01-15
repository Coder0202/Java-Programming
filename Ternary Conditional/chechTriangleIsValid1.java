import java.util.*;

class chechTriangleIsValid {
    public static void main(String x[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the first side of the triangle:");
        int firstSide = sc.nextInt();

        System.out.println("Enter the second side of the triangle:");
        int secondSide = sc.nextInt();

        System.out.println("Enter the third side of the triangle:");
        int thirdSide = sc.nextInt();

        // Apply the Triangle Inequality Theorem
        // All three conditions must be true for a valid triangle
        if ((firstSide + secondSide > thirdSide) && // Sum of side1 and side2 must be GREATER THAN side3
            (firstSide + thirdSide > secondSide) && // Sum of side1 and side3 must be GREATER THAN side2
            (secondSide + thirdSide > firstSide)) { // Sum of side2 and side3 must be GREATER THAN side1
            System.out.println("The triangle is Valid.");
        } else {
            System.out.println("The triangle is Invalid.");
        }

        sc.close(); // Good practice to close the scanner to prevent resource leaks
    }
}