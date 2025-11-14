public class Square {

    public static void drawSquare(int w, int h) {

        String row = "*".repeat(w);

        for (int i = 0; i < h; i++) {
            System.out.println(row);
        }
    }
}
