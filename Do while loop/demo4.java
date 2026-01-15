import java.util.Scanner;

class demo4{
    public static void main(String c[]){
        int a[]=new int[5];
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter Array elements");
        for(int i=0;i<a.length;i++){
            a[i]=sc.nextInt();
        }
        System.out.println("Display Array elements");
        for(int i=0;i<a.length;i++){
            System.out.println("Array element at index:"+a[i]);
        }
    }
}