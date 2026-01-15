/* Q3.Write a menu-driven program using switch and do-while to perform operations on a single character:
Check if the character is an alphabet.
If alphabet, check vowel or consonant.
If digit, check even or odd.
Convert uppercase to lowercase or vice versa.
Exit the program
*/
import java.util.*;
class thirdMenuDriven
{
    public static void main(String x[])
     {
        Scanner sc=new Scanner(System.in);
        System.out.println("1.Check if the character is an alphabet.");
        System.out.println("2.If alphabet, check vowel or consonant.");
        System.out.println("3.If digit, check even or odd.");
        System.out.println("4.Convert uppercase to lowercase or vice versa.");
        System.out.println("5.Exit the program.");

        do {System.out.println("Enter your choice:");
        int choice=sc.nextInt();
            switch(choice){
                case 1:System.out.print("Enter alphabet:");
                        char ck=sc.next().charAt(0);
                        if(Character.isAlphabetic(ck)){
                            System.out.println(ck+" is an alphabet.");
                         }else{
                                System.out.println(ck+" is not an alphabet.");
                            }break;
                case 2: System.out.print("Enter charactar:");
                        char ch=sc.next().charAt(0);  
                        if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U'){
                            System.out.println("vowel");
                        }else{
                            System.out.println("not vowel");
                        }      
                    break;
                case 3: System.out.print("Enter Number:");
                        int num=sc.nextInt();  
                        if(num%2==0){
                            System.out.println("Even");
                        }else{
                            System.out.println("odd");
                        }      
                    break;  
                case 4:System.out.print("Enter alphabet:");
                        String str=sc.next();
                        System.out.println("Lower Case String Is:"+str.toLowerCase());
                            break;   
                 case 5:System.out.print("Enter alphabet:");
                        System.exit(0);
                            break;                     
            }
        }while(true);
     }
}