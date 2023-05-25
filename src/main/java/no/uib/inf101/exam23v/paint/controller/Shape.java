package no.uib.inf101.exam23v.paint.controller;

import java.awt.Color;

/**Represents a shape in the drawing program 
 * 
 * @param x
 * @param y
 * @param color
 * 
 * */ 
public class Shape {
    public static final int SIZE = 10;

    private int x;
    private int y;
    private Color color;

    //Constructor:
    public Shape(int x, int y, Color color) {
        this.x = x;
        this.y = y;
        this.color = color;
    }

    //Getters:
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public Color getColor() {
        return color;
    }
}
