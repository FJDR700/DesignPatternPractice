package facade;

import facade.shapes.*;

public class ShapeMaker {
    private Shape circle, rectangle,square,triangle;

    public ShapeMaker() {
        circle = new Circle();
        rectangle = new Rectangle();
        square = new Square();
        triangle = new Triangle();
    }

    public void drawCircle() {circle.draw();}
    public void drawRectangle() {rectangle.draw();}
    public void drawSquare() {square.draw();}
    public void drawTriangle() {triangle.draw();}
}
