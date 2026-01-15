import java.util.*;
import java.util.concurrent.*;
class a{
public static void main(String x[])
{
CopyOnWriteArrayList<Integer> list = new CopyOnWriteArrayList<>();
list.add(10);
list.add(20);

Iterator<Integer> it = list.iterator();
while(it.hasNext()) {
    System.out.println(it.next());
    list.add(30);  
}

}
}