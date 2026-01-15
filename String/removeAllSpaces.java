/* Q16. Write a program to remove all spaces from a string.
 Input : Java Programming
 Output : JavaProgramming
 */
class removeAllSpaces
{
 public static void main(String x[])
 {
   String s="Java Programming";
   
   String s2 = s.replaceAll("\\s+", "");
   
   System.out.print(s2);
 }
}