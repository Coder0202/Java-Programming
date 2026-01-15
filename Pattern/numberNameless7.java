 class numberNameless7 {
    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) {
            for (int j = 1; j <= 2 * (5 - i) - 1; j++) {
                if (j <= 5 - i) {
                    System.out.print(j);
                } else {
                    System.out.print(2 * (5 - i) - j);
                }
            }
            System.out.println();
        }
    }
}
