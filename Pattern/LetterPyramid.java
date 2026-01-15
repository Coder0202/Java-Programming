class LetterPyramid {
    public static void main(String[] args) {
     
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 2 * i + 1; j++) {
                if (j <= i) {
                    System.out.print((char)('A' + i - j));
                } else {
                    System.out.print((char)('A' + j - i));
                }
            }
            System.out.println();
        }
    }
}
