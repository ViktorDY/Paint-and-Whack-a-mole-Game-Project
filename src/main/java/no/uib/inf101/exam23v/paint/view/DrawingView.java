package no.uib.inf101.exam23v.paint.view;

import no.uib.inf101.exam23v.paint.model.DrawingModel;
import no.uib.inf101.exam23v.paint.controller.Shape;
import no.uib.inf101.exam23v.paint.view.DrawingView;

import javax.swing.JPanel;
import javax.swing.border.Border;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.util.List;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class DrawingView extends JPanel {
    // Instance variables
    private DrawingModel model;

    public JButton resetButton;
    public JButton saveButton;

    public JButton colorButtonRed;
    public JButton colorButtonBlue;
    public JButton colorButtonYellow;
    public JButton colorButtonGreen;
    public JButton colorButtonBlack;
    public JButton colorButtonWhite;
    public Color currentColor;

    private int startX;
    private int startY;
    private Color color;
    Shape shape = new Shape(startX, startY, color);

    public Object redButton;

    // Constructor
    /**Adds Color buttons to the paint applcation
    * 
    * COLOR BUTTONS:(public for unit testing)
    * @param colorButtonRed
    * @param colorButtonBlue
    * @param colorButtonYellow
    * @param colorButtonGreen
    * @param colorButtonBlack
    * @param colorButtonWhite
    * 
    * FUNCTIONALITY BUTTONS:(public for unit testing)
    * @param resetButton
    * @param saveButton
    * 
    */
    public DrawingView(DrawingModel model) {
        this.model = model;
        setBackground(Color.WHITE);

        // RESET BUTTON:
        resetButton = new JButton("Reset Board");
        resetButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                model.clearShapes(); // Clear the list of shapes in the model
                repaint(); // Repaint the view
            }
        });
        resetButton.setBounds(600,600,20,20);
        add(resetButton);

        // COLORS:
        colorButtonRed = new JButton("Red");
        colorButtonRed.setBackground(Color.RED);
        colorButtonRed.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                currentColor = Color.RED;
                
            } 
        });
        if(colorButtonRed.isSelected()) {
            Border line = new LineBorder(Color.BLACK);
            Border margin = new EmptyBorder(5, 15, 5, 15);
            Border compound = new CompoundBorder(line, margin);
            colorButtonRed.setBorder(compound);
            colorButtonRed.setFocusable(false);
        } 

        colorButtonBlue = new JButton("Blue");
        colorButtonBlue.setBackground(Color.BLUE);
        colorButtonBlue.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                currentColor = Color.BLUE;
            }
        });
        if(colorButtonBlue.isSelected()) {
            Border line = new LineBorder(Color.BLACK);
            Border margin = new EmptyBorder(5, 15, 5, 15);
            Border compound = new CompoundBorder(line, margin);
            colorButtonBlue.setBorder(compound);
            colorButtonBlue.setFocusable(false);
        } 

        colorButtonYellow = new JButton("Yellow");
        colorButtonYellow.setBackground(Color.YELLOW);
        colorButtonYellow.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                currentColor = Color.YELLOW;
            }
        });
        if(colorButtonYellow.isSelected()) {
            Border line = new LineBorder(Color.BLACK);
            Border margin = new EmptyBorder(5, 15, 5, 15);
            Border compound = new CompoundBorder(line, margin);
            colorButtonYellow.setBorder(compound);
            colorButtonYellow.setFocusable(false);
        } 

        colorButtonGreen = new JButton("Green");
        colorButtonGreen.setBackground(Color.GREEN);
        colorButtonGreen.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                currentColor = Color.GREEN;
            }
        });
        if(colorButtonGreen.isSelected()) {
            Border line = new LineBorder(Color.BLACK);
            Border margin = new EmptyBorder(5, 15, 5, 15);
            Border compound = new CompoundBorder(line, margin);
            colorButtonGreen.setBorder(compound);
            colorButtonGreen.setFocusable(false);
        } 

        colorButtonBlack = new JButton("Black");
        colorButtonBlack.setBackground(Color.BLACK);
        colorButtonBlack.setForeground(Color.WHITE);

        colorButtonBlack.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                currentColor = Color.BLACK;
            }
        });
        if(colorButtonBlack.isSelected()) {
            Border line = new LineBorder(Color.WHITE);
            Border margin = new EmptyBorder(5, 15, 5, 15);
            Border compound = new CompoundBorder(line, margin);
            colorButtonBlack.setBorder(compound);
            colorButtonBlack.setFocusable(false);
        } 

        colorButtonWhite = new JButton("Eraser");
        colorButtonWhite.setBackground(Color.WHITE);
        colorButtonWhite.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                currentColor = Color.WHITE;
            }
        });
        if(colorButtonWhite.isSelected()) {
            Border line = new LineBorder(Color.BLACK);
            Border margin = new EmptyBorder(5, 15, 5, 15);
            Border compound = new CompoundBorder(line, margin);
            colorButtonWhite.setBorder(compound);
            colorButtonWhite.setFocusable(false);
        } 

        add(colorButtonBlack);
        add(colorButtonWhite);
        add(colorButtonRed);
        add(colorButtonYellow);
        add(colorButtonGreen);
        add(colorButtonBlue);

        currentColor = Color.BLACK;

        // SAVE BUTTON:
        saveButton = new JButton("Save Image");
        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveCanvasAsImage(); // Call the method to save the canvas as an image
            }
        });
        add(saveButton);

        // MOUSE PRESS LISTENER:
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                startX = e.getX();
                startY = e.getY();
                createShape(startX, startY);
                repaint(); // Repaint the view
            }
        });

        
        // MOUSE MOTION LISTENER:
        addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                int currentX = e.getX();
                int currentY = e.getY();
                createShape(currentX, currentY);
                repaint(); // Repaint the view
            }
        });



    }

    
    /** Method to save the canvas as an image
     * 
     * @param image
    */
    private void saveCanvasAsImage() {
        BufferedImage image = new BufferedImage(getWidth(), getHeight(), BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = image.createGraphics();
        paint(g2d);
        g2d.dispose();

        JFileChooser fileChooser = new JFileChooser();
        int userSelection = fileChooser.showSaveDialog(this);
        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File fileToSave = fileChooser.getSelectedFile();
            try {
                ImageIO.write(image, "PNG", fileToSave);
                JOptionPane.showMessageDialog(this, "Image saved successfully!");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error saving image: " + ex.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**Method to create a shape(drawing dots or pencil dots) and add it to the model
     */
    private void createShape(int x, int y) {
        Shape shape = new Shape(x, y, currentColor);
        model.addShape(shape);
        repaint();
    }

    /** Draw Canvas
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw all the shapes stored in the model
        List<Shape> shapes = model.getShapes();
        for (Shape shape : shapes) {
            g.setColor(shape.getColor());
            g.fillOval(shape.getX(), shape.getY(), Shape.SIZE, Shape.SIZE);
        }
    }

}
