package factory;

import factory.shapes.Shape;

import java.util.ArrayList;
import java.util.List;


public class FactoryPatternDemo {
    static void main(String[] args) {

        ShapeFactory shapeFactory = new ShapeFactory();
        String[] script = {"CIRCLE", "RECTANGLE", "SQUARE", "TRIANGLE"};
        List<Shape> shapes = new ArrayList<>();

        for (String s : script) {
            shapes.add(shapeFactory.getShape(s));
        }

        for (Shape shape : shapes) {
            shape.draw();
        }
    }
}
