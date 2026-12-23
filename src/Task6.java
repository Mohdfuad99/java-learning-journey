public class Task6 {
    public static void main(String[] args) {
        for (int r = 1; r <= 9; r++) {
            for (int c = 1; c <= 9; c++) {
                if ((c + r) % 2 == 0) {
                    System.out.print("*");
                } else {
                    System.out.print(".");
                }
            }
            System.out.println();
        }
    }
}
