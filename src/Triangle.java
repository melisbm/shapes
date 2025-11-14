import java.util.*;

public class Triangle {

    private final int height;

    public Triangle(int height){
        this.height = height;
    }

    public void drawTriangle() {

        int spacesLength = height - 1;

        for (int i = 1; i <= height; i++) {
            System.out.println(" ".repeat(spacesLength--) + "*".repeat((i * 2) - 1));
        }
    }

    public void drawInvertedTriangle() {

        int rowLength = (height * 2) - 1;

        for (int i = 0; i < height; i++) {
            System.out.println(" ".repeat(i) + "*".repeat(rowLength));
            rowLength -= 2;
        }
    }

    public void drawHalfTriangle() {
        String row = "";

        for (int i = 0; i < height; i++) {
            row += "*";
            System.out.println(row);
        }
    }

    public void drawInvertedHalfTriangle() {
        for (int i = 0; i < height; i++) {
            System.out.println("*".repeat(height - i));
        }
    }
}
