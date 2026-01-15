class rhombus
{ public static void main(String x[])
{ int n=4;
for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n + n - 1; j++) {
                if (j <= n-i ) {
                    System.out.print(" ");
                } else  if (j < n - i + n){
                    System.out.print("*");
                }
            }
            System.out.println();
        }

}
}