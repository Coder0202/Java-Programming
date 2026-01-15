import java.util.*;
class VectorParameterPlusDeflat
{
public static void main(String x[])
{
Vector v=new Vector(5,2);
int capacity=v.capacity();
System.out.println(capacity);
System.out.println();
v.add(1);
v.add(2);
v.add(3);
v.add(4);
v.add(5);
v.add(6);

int size =v.size();
System.out.println(size);
System.out.println();
 capacity=v.capacity();
System.out.println(capacity);


}
}