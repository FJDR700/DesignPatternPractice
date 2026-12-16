package factory;

import factory.shapes.Shape;

import java.util.ArrayList;
import java.util.List;


public class FactoryPatternDemo {
    static void main(String[] args) {

        ShapeFactory shapeFactory = new ShapeFactory();
        String[] blueprints = {"CIRCLE", "RECTANGLE", "SQUARE", "TRIANGLE"};
        List<Shape> shapes = new ArrayList<>();

        for (String blueprint : blueprints) {
            shapes.add(shapeFactory.getShape(blueprint));
        }

        for (Shape shape : shapes) {
            shape.draw();
        }
    }
}
