package no.uib.inf101.exam23v.paint;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.awt.Color;

import org.junit.jupiter.api.Test;

import no.uib.inf101.exam23v.paint.controller.DrawingController;
import no.uib.inf101.exam23v.paint.controller.Shape;
import no.uib.inf101.exam23v.paint.model.DrawingModel;
import no.uib.inf101.exam23v.paint.view.DrawingView;

public class PaintTests {
    //Tests completed, but not made by Github Copilot to 
    //save time with repetitive code writing
    
    //write a test about the reset button in DrawingView
    @Test
    public void testResetButton() {
        DrawingModel model = new DrawingModel();
        DrawingView view = new DrawingView(model);
        DrawingController controller = new DrawingController(model, view);

        //add a shape to the model
        model.addShape(new Shape(0, 0, Color.BLACK));

        //check that the model is not empty
        assertFalse(model.getShapes().isEmpty());

        //click the reset button
        view.resetButton.doClick();

        //check that the model is empty
        assertTrue(model.getShapes().isEmpty());
    }

    //write a test about the red button in DrawingView
    @Test
    public void testRedButton() {
        DrawingModel model = new DrawingModel();
        DrawingView view = new DrawingView(model);
        DrawingController controller = new DrawingController(model, view);

        //click the red button
        view.colorButtonRed.doClick();

        //check that the color of the model is red
        assertTrue(view.currentColor.equals(Color.RED));
    }
    
    //write a test about the blue button in DrawingView
    @Test
    public void testBlueButton() {
        DrawingModel model = new DrawingModel();
        DrawingView view = new DrawingView(model);
        DrawingController controller = new DrawingController(model, view);

        //click the blue button
        view.colorButtonBlue.doClick();

        //check that the color of the model is blue
        assertTrue(view.currentColor.equals(Color.BLUE));
    }

    //write a test about the yellow button in DrawingView
    @Test
    public void testYellowButton() {
        DrawingModel model = new DrawingModel();
        DrawingView view = new DrawingView(model);
        DrawingController controller = new DrawingController(model, view);

        //click the yellow button
        view.colorButtonYellow.doClick();

        //check that the color of the model is yellow
        assertTrue(view.currentColor.equals(Color.YELLOW));
    }

    //write a test about the green button in DrawingView
    @Test
    public void testGreenButton() {
        DrawingModel model = new DrawingModel();
        DrawingView view = new DrawingView(model);
        DrawingController controller = new DrawingController(model, view);

        //click the green button
        view.colorButtonGreen.doClick();

        //check that the color of the model is green
        assertTrue(view.currentColor.equals(Color.GREEN));
    }

    //write a test about the black button in DrawingView
    @Test
    public void testBlackButton() {
        DrawingModel model = new DrawingModel();
        DrawingView view = new DrawingView(model);
        DrawingController controller = new DrawingController(model, view);

        //click the black button
        view.colorButtonBlack.doClick();

        //check that the color of the model is black
        assertTrue(view.currentColor.equals(Color.BLACK));
    }

    //write a test about the white button in DrawingView
    @Test
    public void testWhiteButton() {
        DrawingModel model = new DrawingModel();
        DrawingView view = new DrawingView(model);
        DrawingController controller = new DrawingController(model, view);

        //click the white button
        view.colorButtonWhite.doClick();

        //check that the color of the model is white
        assertTrue(view.currentColor.equals(Color.WHITE));
    }

    //write a test about addShape() in DrawingModel
    @Test
    public void testAddShape() {
        DrawingModel model = new DrawingModel();

        //add a shape to the model
        model.addShape(new Shape(0, 0, Color.BLACK));

        //check that the model is not empty
        assertFalse(model.getShapes().isEmpty());
    }

    //write a test about clearShapes() in DrawingModel
    @Test
    public void testClearShapes() {
        DrawingModel model = new DrawingModel();

        //add a shape to the model
        model.addShape(new Shape(0, 0, Color.BLACK));

        //check that the model is not empty
        assertFalse(model.getShapes().isEmpty());

        //clear the model
        model.clearShapes();

        //check that the model is empty
        assertTrue(model.getShapes().isEmpty());
    }
    
}
