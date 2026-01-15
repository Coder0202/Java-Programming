import java.util.*;
public class TestArrayListApplication {
	public static void main(String[] args) {
		ArrayList al = new ArrayList();
		do {
			System.out.println("1:Add Data");
			System.out.println("2:View Data");
			System.out.println("3:Search Data");
			System.out.println("4:delete data from arraylist");
			System.out.println("5:Check The size of ArrayList");
			Scanner xyz = new Scanner(System.in);
			System.out.println("Enter your choice");
			int choice = xyz.nextInt();
			switch (choice) {
			case 1:
				System.out.println("Enter value in collection");
				int val = xyz.nextInt();
				boolean b = al.add(val);
				if (b) {
					System.out.println("Value added in collection");
				} else {
					System.out.println("Value not added in collection");
				}
				break;
			case 2:
				for (Object obj : al) {
					System.out.println(obj);
				}
				break;
			case 3:
				System.out.println("Enter data for search");
				int data = xyz.nextInt();
				b = al.contains(data);
				if (b) {
					System.out.println("Data found");
				} else {
					System.out.println("data not found");
				}
				break;
			case 4:
				System.out.println("Enter data for delete");
				data = xyz.nextInt();
				int index = al.indexOf(data);
				if (index != -1) {
					al.remove(index);
					System.out.println("Data deleted");
				} else {
					System.out.println("Data not found");
				}
				break;
			case 5:
				int size = al.size();
				System.out.println("Size of ArrayList is " + size);
				break;
			case 6:
				System.exit(0);
				break;
			default:
				System.out.println("Wrong choice");
			}
		} while (true);
	}
}
