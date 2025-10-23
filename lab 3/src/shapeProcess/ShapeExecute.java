package shapeProcess;

import shapePack.*;

public class ShapeExecute {
    public static void main(String[] args) {
        Square square = new Square();
        square.printShape();
        square.printRectangle();
        square.printSquare();

        System.out.println("----");

        SemiCircle semiCircle = new SemiCircle();
        semiCircle.printShape();
        semiCircle.printSemiCircle();
        semiCircle.printCircle();
    }
}