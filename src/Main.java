import java.util.*;

public class Main {
     public static void main(String[] args) {

         Scanner sc = new Scanner(System.in);

         boolean running = true;

         while(running){
             System.out.println("1. Draw Triangle");
             System.out.println("2. Draw Square");
             System.out.println("3. Draw Rhombus");
             System.out.println("4. Draw Butterfly");

             int option = sc.nextInt();

             switch(option){
                 //Exit program
                 case 0:
                     running = false; break;

                 //Draw a Triangle
                 case 1:

                     System.out.println("1. Triangle");
                     System.out.println("2. Inverted triangle");
                     System.out.println("3. Half triangle");
                     System.out.println("4. Inverted half triangle");

                     int triangleOption = sc.nextInt();

                     switch(triangleOption){
                         case 0: break;
                         case 1:
                             int n1 = sc.nextInt();
                             Triangle triangle = new Triangle(n1);
                             triangle.drawTriangle();
                             break;
                         case 2:
                             int n2 = sc.nextInt();
                             break;
                         case 3:
                             int n3 = sc.nextInt();
                             HalfTriangle.drawHalfTriangle(n3);
                             break;
                         case 4:
                             int n4 = sc.nextInt();
                             HalfTriangle.drawInvertedHalfTriangle(n4);
                             break;
                     }
                     break;

                 //Draw a Square
                 case 2:
                     int h = sc.nextInt();
                     int w = sc.nextInt();
                     Square.drawSquare(w, h);
                     break;

                //Draw a Rhombus
                 case 3:
                     int h1 = sc.nextInt();
                     Rhombus rhombus = new Rhombus(h1);
                     rhombus.drawRhombus();
                     break;

                //Draw a butterfly
                 case 4:
                     int a = sc.nextInt();
                     Butterfly butterfly = new Butterfly(a);
                     butterfly.drawButterfly();
                     break;
             }
         }
     }
}
