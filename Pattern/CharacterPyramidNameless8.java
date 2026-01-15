 class CharacterPyramidNameless8 {
    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) {
            for (int j = 1; j <= 9; j++) {
                if (j <= 5 - i) {
                    System.out.print((char)('A' + j - 1));
                } else if (j > 5 - i && j < 5 + i + 1) {
                    System.out.print(" ");
                } else {
                    System.out.print((char)('A' + (2 * 5 - j) - 1));
                }
            }
            System.out.println();
        }
    }
}
