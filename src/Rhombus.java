public class Rhombus {

    public static void drawRhombus(int n){
        drawUpperTriangle(n/2);
        if (n % 2 != 0) System.out.println("*".repeat(n));
        drawBottomTriangle(n/2);
    }

    private static void drawUpperTriangle(int n) {

        int spacesLength = n - 1;

        for (int i = 1; i <= n; i++) {
            System.out.println(" ".repeat(spacesLength-- + 1) + "*".repeat((i * 2) - 1));
        }
    }

    private static void drawBottomTriangle(int n) {

        int rowLength = (n * 2) - 1;

        for (int i = 0; i < n; i++) {
            System.out.println(" ".repeat(i + 1) + "*".repeat(rowLength));
            rowLength -= 2;
        }
    }
}
