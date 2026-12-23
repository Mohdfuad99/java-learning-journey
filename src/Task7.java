public class Task7 {
    public static int getMax(int a, int b, int c) {
        if (a >= b && a >= c) {
            return a;
        } else if (b >= c && b <= a) {
            return b;
        } else {
            return c;
        }
    }

    public static void main(String []args) {

        System.out.println(getMax(7,5,2));

        }
    }
