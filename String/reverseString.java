/* Q6. Write a program to reverse a given string.
 Input : Java
 Output : avaJ
 */
class reverseString
{
 public static void main(String x[])
 {
	 String s="JAVA";
	 char[] ch=s.toCharArray();
	 for(int i=0,j=ch.length-1;i<j;i++,j--)
	 { 
        char temp=ch[i];
		ch[i]=ch[j];
		ch[j]=temp;
		
	 }
	 System.out.print(new String(ch));
	 
 
 }
}