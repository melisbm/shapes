import java.util.*;

public class Main {
     public static void main(String[] args) {

         Scanner sc = new Scanner(System.in);
         boolean running = true;
         while(running){
             System.out.println("1. Draw Triangle");
             System.out.println("2. Draw Square");
             System.out.println("3. Draw Rhombus");
             System.out.println("4. ????");
             int option = sc.nextInt();
             switch(option){
                 case 0:
                     running = false; break;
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
                             Triangle.drawTriangle(n1);
                             break;
                         case 2:
                             int n2 = sc.nextInt();
                             Triangle.drawInvertedTriangle(n2);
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
                 case 2:
                     int h = sc.nextInt();
                     int w = sc.nextInt();
                     Square.drawSquare(w, h);
                     break;
                 case 3:
                     int h1 = sc.nextInt();
                     Rhombus rhombus = new Rhombus(h1);
                     rhombus.drawRhombus();
                     break;
             }
         }
     }
}
