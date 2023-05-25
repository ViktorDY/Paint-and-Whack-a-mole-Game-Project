package no.uib.inf101.exam23v.paint.model;

import no.uib.inf101.exam23v.paint.model.DrawingModel;
import no.uib.inf101.exam23v.paint.controller.Shape;


import java.util.ArrayList;
import java.util.List;

/**Represents the state of the drawing program 
 * 
 * @param shapes
*/
public class DrawingModel {
    private List<Shape> shapes;

    //Constructor:
    public DrawingModel() {
        shapes = new ArrayList<>();
    }

    public void addShape(Shape shape) {
        shapes.add(shape);
    }

    public List<Shape> getShapes() {
        return shapes;
    }

    public void clearShapes() {
        shapes.clear();
    }
}




