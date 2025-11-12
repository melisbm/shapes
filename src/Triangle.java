import java.util.*;

public class Triangle {

    public static void drawTriangle(int n) {

        int spacesLength = n - 1;

        for (int i = 1; i <= n; i++) {
            System.out.println(" ".repeat(spacesLength--) + "*".repeat((i * 2) - 1));
        }
    }

    public static void drawInvertedTriangle(int n) {

        int rowLength = (n * 2) - 1;

        for (int i = 0; i < n; i++) {
            System.out.println(" ".repeat(i) + "*".repeat(rowLength));
            rowLength -= 2;
        }
    }
}
