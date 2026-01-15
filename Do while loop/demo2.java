import java.util.*;
class HappyNumber{
public static void main(String x[])
{ 
 Scanner sc=new Scanner(System.in);
int num, digit, sum = 0;
System.out.print("Enter number");
num=sc.nextInt();
while(num > 0 || sum > 9) {
        if(num == 0){
            num = sum;
            sum = 0;
        }
        digit = num % 10;
        sum += digit * digit;
        num /= 10;
    }
 String str=(sum == 1)? "It is a happy number":"It is not a happy number";
  System.out.println(str);
}
}