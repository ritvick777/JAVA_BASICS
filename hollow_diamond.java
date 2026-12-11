
class HollowDiamond {
    public static void main(String[] args) {
        int n = 5;

        // Upper half
        for (int i = 1; i <= n; i++) {

            // Left spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }

            // Left star
            System.out.print("*");

            // Middle spaces
            for (int j = 1; j <= 2 * i - 3; j++) {
                System.out.print(" ");
            }

            // Right star
            if (i > 1) {
                System.out.print("*");
            }

            System.out.println();
        }

        // Lower half
        for (int i = n - 1; i >= 1; i--) {

            // Left spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }

            // Left star
            System.out.print("*");

            // Middle spaces
            for (int j = 1; j <= 2 * i - 3; j++) {
                System.out.print(" ");
            }

            // Right star
            if (i > 1) {
                System.out.print("*");
            }

            System.out.println();
        }
    }
}
