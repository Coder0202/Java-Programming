import java.util.*;
class VectorParameter
{
public static void main(String x[])
{
Vector v=new Vector(5);
v.add(1);
v.add(2);
v.add(3);
v.add(4);
v.add(5);
v.add(6);

int size =v.size();
System.out.println(size);
System.out.println();
int capacity=v.capacity();
System.out.println(capacity);


}
}