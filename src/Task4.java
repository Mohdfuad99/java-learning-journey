public class Task4 {
    public static void main(String[] args) {
        for (int r = 1; r <= 7; r++) {
            for (int c = r; c <= 7; c++) {
                if (r == 3) {
                    System.out.print(".");
                } else {
                    System.out.print("*");
                }
            }
            System.out.println();
        }
    }
}
