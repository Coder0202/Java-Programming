import java.util.*;
class checkVowel
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
char A=sc.next().charAt(0);
String str=(A=='a'||A=='e'||A=='i'||A=='o'||A=='u'||A=='A'||A=='E'||A=='I'||A=='O'||A=='U')?"Vowel":"Not Vowel";
System.out.println(str);

}
}