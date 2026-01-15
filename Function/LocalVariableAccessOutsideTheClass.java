public class LocalVariableAccessOutsideTheClass 
{ public static void main(String[] args) 
    {
        //method(12);
        int a=12;
        method(a);

    
}
   public static void method(int a)
   {
    int b=10;
    System.out.println(a+b);
   } 
}
