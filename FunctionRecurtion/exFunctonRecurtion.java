
public class exFunctonRecurtion 
{
    public static void main(String[] args) 
    { 
        show(1);
        
    }
    public static void show(int x) 
    {
        if(x==10)
        {
            System.out.println("End");
        }else{
            System.out.println(x);
            show(++x);
        }
        
    }
    
}
