package no.uib.inf101.exam23v.paint;

import no.uib.inf101.exam23v.paint.model.DrawingModel;
import no.uib.inf101.exam23v.paint.controller.DrawingController;
import no.uib.inf101.exam23v.paint.view.DrawingView;

import javax.swing.JFrame;
import java.awt.*;

public class PaintMain {
  /**Main file to run the app: */
  public static void main(String[] args) {
    DrawingModel model = new DrawingModel();
    DrawingView view = new DrawingView(model);
    DrawingController controller = new DrawingController(model, view);
    

    JFrame frame = new JFrame("Drawing Program");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setMinimumSize(new Dimension(600, 600));
    frame.setTitle("INF101 Paint");
    frame.getContentPane().add(view);
    frame.pack();
    frame.setVisible(true);
}
}
