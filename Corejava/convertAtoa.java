import java.util.*;
class convertAtoa
{
public static void main(String c[])
{
Scanner sc=new Scanner(System.in);
char ch=sc.next().charAt(0);
int value=(int)ch;
if(value<=122&&value>=97){
int Value1=(value-32);
char Apar=(char)Value1;
System.out.print(Apar);
}else{
int Value1=(value+32);
char Apar=(char)Value1;
System.out.print(Apar);

}

}
}