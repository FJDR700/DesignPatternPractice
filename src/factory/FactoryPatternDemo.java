package factory;

import factory.shapes.Shape;


public class FactoryPatternDemo {
    static void main(String[] args) {

        ShapeFactory shapeFactory = new ShapeFactory();
        String[] shapes = {"CIRCLE", "RECTANGLE", "SQUARE", "TRIANGLE"};

        for (String s : shapes) {
            Shape shape = shapeFactory.getShape(s);
            shape.draw();
        }
    }
}
