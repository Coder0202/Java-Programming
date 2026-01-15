import java.util.*;
class giveGarde
{
public static void main(String c[])
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter A Mark:");
int mark=sc.nextInt();
String Str=mark>=90?"A Grade":mark>=80&&mark<=89?"B Grade":mark>=70&&mark<=79?"C Grade":mark<=70?"F Grade":"No Grade";
System.out.print(Str);
}
}