 class number01Nameless5 {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 10 ; j++) {
                if (j <= i) {
                    System.out.print(j % 2 == 1 ? "0" : "1");
                } else if (j > i && j <= 5 * 2 - i) {
                    System.out.print(" ");
                } else {
                    int k = j - (5 * 2 - i);
                    System.out.print(k % 2 == 1 ? "0" : "1");
                }
            }
            System.out.println();
        }
    }
}
