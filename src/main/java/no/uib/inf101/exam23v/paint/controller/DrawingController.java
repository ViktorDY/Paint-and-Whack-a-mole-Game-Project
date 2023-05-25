package no.uib.inf101.exam23v.paint.controller;

import no.uib.inf101.exam23v.paint.model.DrawingModel;
import no.uib.inf101.exam23v.paint.view.DrawingView;

/**Handles user events and updates the model and view accordingly
 * 
 * @param model
 * @param view
 * */ 
public class DrawingController {
    private DrawingModel model;
    private DrawingView view;
    
    //Constructor:
    public DrawingController(DrawingModel model, DrawingView view) {
        this.model = model;
        this.view = view;
    }
}
