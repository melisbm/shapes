public class HalfTriangle {
    public static void drawHalfTriangle(int n) {
        String row = "";

        for (int i = 0; i < n; i++) {
            row += "*";
            System.out.println(row);
        }
    }

    public static void drawInvertedHalfTriangle(int n) {
        for (int i = 0; i < n; i++) {
            System.out.println("*".repeat(n - i));
        }
    }
}
