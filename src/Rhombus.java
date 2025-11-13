public class Rhombus {

    private final int height;

    public Rhombus(int height) {
        if (height < 0 || height > 100) {
            throw new IllegalArgumentException(
                "Height must be between 0 and 100 (got " + height + ")"
            );
        }
        this.height = height;
    }

    public void drawRhombus(){
        drawUpperTriangle(height/2);
        if (height % 2 != 0) System.out.println("*".repeat(height));
        drawBottomTriangle(height/2);
    }

    private void drawUpperTriangle(int n) {

        int spacesLength = n - 1;

        for (int i = 1; i <= n; i++) {
            System.out.println(" ".repeat(spacesLength-- + 1) + "*".repeat((i * 2) - 1));
        }
    }

    private void drawBottomTriangle(int n) {

        int rowLength = (n * 2) - 1;

        for (int i = 0; i < n; i++) {
            System.out.println(" ".repeat(i + 1) + "*".repeat(rowLength));
            rowLength -= 2;
        }
    }
}
