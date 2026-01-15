import java.util.Scanner;
class UniquePairs {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter the Array Size:");
    int n=sc.nextInt();
    System.out.print("Enter the Target Sum:");
    int p=sc.nextInt();
    int arr[] = new int[n];
    System.out.println("Enter the Array Elements:");
    for(int i=0;i<n;i++)
    {
      arr[i]=sc.nextInt();
    }
    System.out.println("Unique pairs in the array:");

    for (int i = 0; i < arr.length; i++) {
      for (int j = i + 1; j < arr.length; j++) {
         if(arr[i]+arr[j]==p){
        boolean isDuplicate = false;

       for (int k = 0; k < i; k++) {
            for (int l = k + 1; l < n; l++) {
              if ((arr[k] == arr[i] && arr[l] == arr[j]) ||
                  (arr[k] == arr[j] && arr[l] == arr[i])) {
                isDuplicate = true;
                break;
          }
        }
    }
         if (isDuplicate) { 
            break;
        }
        
      }
       if (!isDuplicate) {
            System.out.println("(" + arr[i] + "," + arr[j] + ")");
      }
    }
  }
  }
