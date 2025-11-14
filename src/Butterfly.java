public class Butterfly {

    private final int height;

    public Butterfly(int height){
        this.height = height;
    }

    public void drawButterfly(){
        drawUpperButterfly();
        if(height % 2 != 0) System.out.println("*".repeat(height));
        drawBottomButterfly();

    }

    private void drawUpperButterfly(){
        int numAst = 2;
        for(int i = 0; i < height / 2; i++){

            int numSpaces = height - numAst;
            int numAstSide = numAst / 2;

            String side = "*".repeat(numAstSide);
            String space = " ".repeat(numSpaces);

            System.out.printf("%s%s%s%n", side, space, side);

            numAst += 2;
        }
    }

    private void drawBottomButterfly(){
        int numAst = height;
        for(int i = 0; i < (height / 2) ; i++){

            int numSpaces = height - numAst;
            int numAstSide = numAst / 2;

            String side = "*".repeat(numAstSide);
            String space = " ".repeat(numSpaces + ((height % 2 == 0) ? 0 : 1));

            System.out.printf("%s%s%s%n", side, space, side);

            numAst -= 2;
        }
    }
}
