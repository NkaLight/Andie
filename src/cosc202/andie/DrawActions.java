package cosc202.andie;

import java.awt.event.*;
import java.util.ResourceBundle;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import javax.swing.colorchooser.ColorChooserComponentFactory;
import javax.swing.colorchooser.ColorSelectionModel;

import java.awt.*;

import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.event.MouseInputAdapter;

import cosc202.andie.DrawActions.DrawFillAction;
import cosc202.andie.DrawActions.DrawShapeAction;

public class DrawActions {

    private ResourceBundle lan = Andie.lan;

    private boolean drawing;
    private boolean created;

    public DrawActions() {
        this.drawing = false;
        this.created = false;
    }

    /**
     * <p>
     * Generates the Draw menu for the UI
     * </p>
     */
    public JMenu createJMenu() {
        //JMenu colours = new JMenu(lan.getString("colours"));
        //ButtonGroup c = new ButtonGroup();

        /** Colour selection related menu items **/
        /*JRadioButtonMenuItem red = new JRadioButtonMenuItem(new DrawColourAction(lan.getString("red"), null,
                lan.getString("red"), Integer.valueOf(KeyEvent.VK_1), Color.red));
        JRadioButtonMenuItem green = new JRadioButtonMenuItem(new DrawColourAction(lan.getString("green"), null,
                lan.getString("green"), Integer.valueOf(KeyEvent.VK_2), Color.green));
        JRadioButtonMenuItem blue = new JRadioButtonMenuItem(new DrawColourAction(lan.getString("blue"), null,
                lan.getString("blue"), Integer.valueOf(KeyEvent.VK_3), Color.blue));
        JRadioButtonMenuItem yellow = new JRadioButtonMenuItem(new DrawColourAction(lan.getString("yellow"), null,
                lan.getString("yellow"), Integer.valueOf(KeyEvent.VK_4), Color.yellow));
        JRadioButtonMenuItem magenta = new JRadioButtonMenuItem(new DrawColourAction(lan.getString("magenta"), null,
                lan.getString("magenta"), Integer.valueOf(KeyEvent.VK_5), Color.magenta));
        JRadioButtonMenuItem orange = new JRadioButtonMenuItem(new DrawColourAction(lan.getString("orange"), null,
                lan.getString("orange"), Integer.valueOf(KeyEvent.VK_6), Color.orange));
        JRadioButtonMenuItem black = new JRadioButtonMenuItem(new DrawColourAction(lan.getString("black"), null,
                lan.getString("black"), Integer.valueOf(KeyEvent.VK_7), Color.black));
        JRadioButtonMenuItem white = new JRadioButtonMenuItem(new DrawColourAction(lan.getString("white"), null,
                lan.getString("white"), Integer.valueOf(KeyEvent.VK_8), Color.white));
        */
        JMenuItem custom = new JMenuItem(new DrawColourAction(lan.getString("choose") + " " +lan.getString("colour"), null,
                lan.getString("custom_desc"), Integer.valueOf(KeyEvent.VK_C), null));
        
        /** perhaps do a for loop to tidy this **/
        /*
        c.add(red);
        c.add(green);
        c.add(blue);
        c.add(yellow);
        c.add(magenta);
        c.add(orange);
        c.add(black);
        c.add(white);
        
        c.add(custom);
    
        colours.add(red);
        colours.add(green);
        colours.add(blue);
        colours.add(yellow);
        colours.add(magenta);
        colours.add(orange);
        colours.add(black);
        colours.add(white);
        colours.add(custom);
        */
        /** Shape-drawing related menu items **/
        JMenu shapes = new JMenu(lan.getString("shapes"));
        ButtonGroup s = new ButtonGroup();
        JRadioButtonMenuItem rect = new JRadioButtonMenuItem(
                new DrawShapeAction(lan.getString("rectangle"), null, lan.getString("rectangle"), null, "Rectangle"));
        JRadioButtonMenuItem oval = new JRadioButtonMenuItem(
                new DrawShapeAction(lan.getString("oval"), null, lan.getString("oval"), null, "Oval"));
        JRadioButtonMenuItem line = new JRadioButtonMenuItem(
                new DrawShapeAction(lan.getString("line"), null, lan.getString("line"), null, "Line"));
        JRadioButtonMenuItem pencil = new JRadioButtonMenuItem(
                new DrawShapeAction(lan.getString("pencil"), null, lan.getString("pencil"), null, "Pencil"));
        s.add(rect);
        s.add(oval);
        s.add(line);
        s.add(pencil);
        shapes.add(rect);
        shapes.add(oval);
        shapes.add(line);
        shapes.add(pencil);

        /** Filled-drawing related menu item **/
        JCheckBoxMenuItem fill = new JCheckBoxMenuItem(
                new DrawFillAction(lan.getString("fill"), null, lan.getString("fill"), null));
        shapes.add(fill);

         /** Draw menu button, and subsequent menu items **/
        JMenu drawMenu = new JMenu(lan.getString("draw"));
        drawMenu.add(new JCheckBoxMenuItem(new DrawAction(lan.getString("draw_on"), null, lan.getString("draw_on"),
                Integer.valueOf(KeyEvent.VK_D))));
        //drawMenu.add(colours);
        drawMenu.add(custom);
        drawMenu.add(shapes);

        return drawMenu;

    }

    /**
     * <p>
     * Action when click Draw checkbox
     * </p>
     */
    public class DrawAction extends ImageAction {
        private DrawingArea d = null;

        /**
         * <p>
         * Create a new DrawAction.
         * </p>
         * 
         * @param name     The name of the action (ignored if null).
         * @param icon     An icon to use to represent the action (ignored if null).
         * @param desc     A brief description of the action (ignored if null).
         * @param mnemonic A mnemonic key to use as a shortcut (ignored if null).
         */
        DrawAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
            putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(mnemonic, ActionEvent.CTRL_MASK));
            this.d = null;
        }

        /**
         * <p>
         * Switches the drawing datafield on/off
         * </p>
         */
        public void actionPerformed(ActionEvent e) {
            if (!created) {
                DrawingArea d = new DrawingArea(target);
                created = true;
            }
            drawing = !drawing;
        }
    }

    /**
     * <p>
     * Action when click a Colour option
     * </p>
     */
    public class DrawColourAction extends ImageAction {
        private Color colour;
        private String name;

        /**
         * <p>
         * Create a new DrawColourAction of a specified colour.
         * </p>
         * 
         * @param name     The name of the action (ignored if null).
         * @param icon     An icon to use to represent the action (ignored if null).
         * @param desc     A brief description of the action (ignored if null).
         * @param mnemonic A mnemonic key to use as a shortcut (ignored if null).
         * @param colour   what colour will be drawn in
         */
        DrawColourAction(String name, ImageIcon icon, String desc, Integer mnemonic, Color colour) {
            super(name, icon, desc, mnemonic);
            this.colour = colour;
            this.name = name;
            putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(mnemonic, 3));
        }

        /**
         * <p>
         * Action when click a Colour option, sets the Colour datafield in the
         * imagepanels draw class
         * </p>
         */
        public void actionPerformed(ActionEvent e) {

            if (name.equals(lan.getString("choose") + " " +lan.getString("colour"))) {
                // This wasn't used for lack of Maori Support.
                /*JColorChooser colorPicker = new JColorChooser();
                colour = JColorChooser.showDialog(colorPicker, "Pick Custom Color", Color.white);
                if (colour == null)
                    return;
                */
                //Note, the image STARTS AT PURE WHITE as there are problems with adjusting the values otherwise
                int a = 255;
                int r = 255;
                int g = 255;
                int b = 255;
                /** Declaring all spinners and their corresponding default value, min and max values, and the increment size **/
                SpinnerNumberModel aColourModel = new SpinnerNumberModel(255, 0, 255, 1);
                SpinnerNumberModel rColourModel = new SpinnerNumberModel(255, 0, 255, 1);
                SpinnerNumberModel gColourModel = new SpinnerNumberModel(255, 0, 255, 1);
                SpinnerNumberModel bColourModel = new SpinnerNumberModel(255, 0, 255, 1);

                /** Creation of all Spinner objects for the custom colour selection **/
                JSpinner aSpinner = new JSpinner(aColourModel);
                JSpinner rSpinner = new JSpinner(rColourModel);
                JSpinner gSpinner = new JSpinner(gColourModel);
                JSpinner bSpinner = new JSpinner(bColourModel);

                /** Labels for each spinner in the appropriate language format **/
                JLabel aLabel = new JLabel(lan.getString("choose") + " Alpha:");
                JLabel rLabel = new JLabel(lan.getString("choose") + " " +
                lan.getString("red") + ":");
                JLabel gLabel = new JLabel(lan.getString("choose") + " " +
                lan.getString("green") + ":");
                JLabel bLabel = new JLabel(lan.getString("choose") + " " +
                lan.getString("blue") + ":");

                /** Creation of the custom colour choice pop up, and its formatting/aesthetics **/
                JLabel colourLabel = new JLabel(lan.getString("colour_preview") + ":");
                JPanel colourPanel = new JPanel();
                JLabel label1 = new JLabel(".");
                colourPanel.setBackground(new Color(r,g,b,a));
                label1.setForeground(new Color(0,0,0,0));
                colourPanel.setBorder(BorderFactory.createBevelBorder(BevelBorder.RAISED,Color.gray,Color.black));
                colourPanel.add(label1);

                JSlider[] sliders = {new JSlider(0,255, a ), new JSlider(0, 255, r), new JSlider(0, 255, g), new JSlider(0, 255, b)}; //initialised an array of sliders, which will represent the argb chanels.
                JLabel[] sliLabels = {new JLabel(lan.getString("choose") + " " + "Alpha:" ), new JLabel(lan.getString("choose") + " " + lan.getString("red") + ":"), new JLabel(lan.getString("choose") + " " + lan.getString("green") + ":" ), new JLabel(lan.getString("choose") + " " + lan.getString("blue") + ":") };// label the sliders array

                //note the background colour by default is (238,238,238,255)
                sliders[0].addChangeListener(new ChangeListener() {
                    @Override
                    public void stateChanged(ChangeEvent e) {
                        int a = sliders[0].getValue();
                        int r = sliders[1].getValue();
                        int g = sliders[2].getValue();
                        int b = sliders[3].getValue();
                        colourPanel.setBackground(new Color(a*r/255 + (255-a)*238/255,a*g/255 + (255-a)*238/255,a*b/255 + (255-a)*238/255,255)); // Update colour with current values
                        aSpinner.setValue(a);
                }
                });
                sliders[1].addChangeListener(new ChangeListener() {
                    @Override
                    public void stateChanged(ChangeEvent e) {
                        int a = sliders[0].getValue();
                        int r = sliders[1].getValue();
                        int g = sliders[2].getValue();
                        int b = sliders[3].getValue();
                        colourPanel.setBackground(new Color(a*r/255 + (255-a)*238/255,a*g/255 + (255-a)*238/255,a*b/255 + (255-a)*238/255,255)); // Update colour with current values
                        rSpinner.setValue(r);
                }
                });
                sliders[2].addChangeListener(new ChangeListener() {
                    @Override
                    public void stateChanged(ChangeEvent e) {
                        int a = sliders[0].getValue();
                        int r = sliders[1].getValue();
                        int g = sliders[2].getValue();
                        int b = sliders[3].getValue();
                        colourPanel.setBackground(new Color(a*r/255 + (255-a)*238/255,a*g/255 + (255-a)*238/255,a*b/255 + (255-a)*238/255,255)); // Update colour with current values
                        gSpinner.setValue(g);
                }
                });
                sliders[3].addChangeListener(new ChangeListener() {
                    @Override
                    public void stateChanged(ChangeEvent e) {
                        int a = sliders[0].getValue();
                        int r = sliders[1].getValue();
                        int g = sliders[2].getValue();
                        int b = sliders[3].getValue();
                        colourPanel.setBackground(new Color(a*r/255 + (255-a)*238/255,a*g/255 + (255-a)*238/255,a*b/255 + (255-a)*238/255,255)); // Update colour with current values
                        bSpinner.setValue(b);
                }
                });
                aSpinner.addChangeListener(new ChangeListener() {
                    @Override
                    public void stateChanged(ChangeEvent e) {
                        int a = aColourModel.getNumber().intValue();
                        int r = rColourModel.getNumber().intValue();
                        int g = gColourModel.getNumber().intValue();
                        int b = bColourModel.getNumber().intValue();
                        colourPanel.setBackground(new Color(a*r/255 + (255-a)*238/255,a*g/255 + (255-a)*238/255,a*b/255 + (255-a)*238/255,255)); // Update colour with current values
                        sliders[0].setValue(a);
                }
                });
                rSpinner.addChangeListener(new ChangeListener() {
                    @Override
                    public void stateChanged(ChangeEvent e) {
                        int a = aColourModel.getNumber().intValue();
                        int r = rColourModel.getNumber().intValue();
                        int g = gColourModel.getNumber().intValue();
                        int b = bColourModel.getNumber().intValue();
                        colourPanel.setBackground(new Color(a*r/255 + (255-a)*238/255,a*g/255 + (255-a)*238/255,a*b/255 + (255-a)*238/255,255)); // Update colour with current values
                        sliders[1].setValue(r);
                }
                });
                gSpinner.addChangeListener(new ChangeListener() {
                    @Override
                    public void stateChanged(ChangeEvent e) {
                        int a = aColourModel.getNumber().intValue();
                        int r = rColourModel.getNumber().intValue();
                        int g = gColourModel.getNumber().intValue();
                        int b = bColourModel.getNumber().intValue();
                        colourPanel.setBackground(new Color(a*r/255 + (255-a)*238/255,a*g/255 + (255-a)*238/255,a*b/255 + (255-a)*238/255,255)); // Update colour with current values
                        sliders[2].setValue(g);
                }
                });
                bSpinner.addChangeListener(new ChangeListener() {
                    @Override
                    public void stateChanged(ChangeEvent e) {
                        int a = aColourModel.getNumber().intValue();
                        int r = rColourModel.getNumber().intValue();
                        int g = gColourModel.getNumber().intValue();
                        int b = bColourModel.getNumber().intValue();
                        colourPanel.setBackground(new Color(a*r/255 + (255-a)*238/255,a*g/255 + (255-a)*238/255,a*b/255 + (255-a)*238/255,255)); // Update colour with current values
                        sliders[3].setValue(b);
                }
                });

                
                JPanel aPanel = new JPanel();
                aPanel.setBackground(new Color(0,0,0,0));
                aPanel.add(sliders[0]);
                aPanel.add(aSpinner);
                JPanel rPanel = new JPanel();
                rPanel.setBackground(new Color(0,0,0,0));
                rPanel.add(sliders[1]);
                rPanel.add(rSpinner);
                JPanel gPanel = new JPanel();
                gPanel.setBackground(new Color(0,0,0,0));
                gPanel.add(sliders[2]);
                gPanel.add(gSpinner);
                JPanel bPanel = new JPanel();
                bPanel.setBackground(new Color(0,0,0,0));
                bPanel.add(sliders[3]);
                bPanel.add(bSpinner);

                Object[] options = {lan.getString("ok"), lan.getString("cancel")};
                Object[] spinnersAndLabels ={colourLabel,colourPanel, sliLabels[0], aPanel, sliLabels[1], rPanel, sliLabels[2],
                    gPanel, sliLabels[3], bPanel};
                
                int option = JOptionPane.showOptionDialog(null, spinnersAndLabels,
                lan.getString("custom_title"), JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.QUESTION_MESSAGE, null, options, null);
                
                
                if (option == JOptionPane.CANCEL_OPTION) {
                
                    return;
                    
                    } else if (option == JOptionPane.OK_OPTION) {
                    
                         a = sliders[0].getValue();
                         r = sliders[1].getValue();
                         g = sliders[2].getValue();
                         b = sliders[3].getValue();
                    
                    }

                colour = new Color(r,g,b,a);
            }

            // colour = colorPicker.getColor();
            target.draw.setColour(colour);
        }
    }

    /**
     * <p>
     * Action when click a Shape option
     * </p>
     */
    public class DrawShapeAction extends ImageAction {
        private String shape;

        /**
         * <p>
         * Create a new DrawShapeAction of a specified shape.
         * </p>
         * 
         * @param name     The name of the action (ignored if null).
         * @param icon     An icon to use to represent the action (ignored if null).
         * @param desc     A brief description of the action (ignored if null).
         * @param mnemonic A mnemonic key to use as a shortcut (ignored if null).
         * @param Shape    what shape to be drawn
         */
        DrawShapeAction(String name, ImageIcon icon, String desc, Integer mnemonic, String shape) {
            super(name, icon, desc, mnemonic);
            this.shape = shape;

        }

        /**
         * <p>
         * Sets the Shape datafield in the Imagepanels Draw class
         * </p>
         */
        public void actionPerformed(ActionEvent e) {
            target.draw.setShape(shape);
        }
    }

    /**
     * <p>
     * Action when click Fill checkbox
     * </p>
     */
    public class DrawFillAction extends ImageAction {
        /**
         * <p>
         * Create a new DrawFillAction.
         * </p>
         * 
         * @param name     The name of the action (ignored if null).
         * @param icon     An icon to use to represent the action (ignored if null).
         * @param desc     A brief description of the action (ignored if null).
         * @param mnemonic A mnemonic key to use as a shortcut (ignored if null).
         */
        DrawFillAction(String name, ImageIcon icon, String desc, Integer mnemonic) {
            super(name, icon, desc, mnemonic);
        }

        /**
         * <p>
         * Switches the fill datafield on/off in the Imagepanels Draw class
         * </p>
         */
        public void actionPerformed(ActionEvent e) {
            target.draw.setFill();
        }
    }

    /**
     * <p>
     * Drawing is a class that allows for the selection of an ImagePanels regions to
     * then draw
     * </p>
     */
    private class DrawingArea extends ImagePanel {
        private ImagePanel panel;
        private boolean hasImage;
        private double scale;

        DrawingArea(ImagePanel panel) {
            this.panel = panel;
            this.scale = panel.getZoom() / 100;
            hasImage = panel.image.hasImage();

            MyListener myListener = new MyListener();
            panel.addMouseListener(myListener);
            panel.addMouseMotionListener(myListener);
        }

        /**
         * <p>
         * MyListener class allows for mouseinputs on the imagepanel to draw on it
         * </p>
         */
        private class MyListener extends MouseInputAdapter {
            private int x0;
            private int y0;            

            public void mousePressed(MouseEvent e) {
                if (drawing && hasImage) {
                    scale = panel.getZoom() / 100;
                    x0 = (int) (e.getX() / scale);
                    y0 = (int) (e.getY() / scale);
                    
                    panel.draw.resetDrawn();
                }
            }

            public void mouseDragged(MouseEvent e) {
                if (drawing && hasImage) {
                    Rectangle r;
                    int x1 = (int) (e.getX() / scale);
                    int y1 = (int) (e.getY() / scale);

                    if (x0 < x1 && y0 < y1) {
                        r = new Rectangle(x0, y0, x1 - x0, y1 - y0);
                        panel.draw.setLine(true);
                    } else if (x0 < x1) {
                        r = new Rectangle(x0, y1, x1 - x0, y0 - y1);
                        panel.draw.setLine(false);
                    } else if (x0 >= x1 && y0 >= y1) {
                        r = new Rectangle(x1, y1, x0 - x1, y0 - y1);
                        panel.draw.setLine(true);
                    } else {
                        r = new Rectangle(x1, y0, x0 - x1, y1 - y0);
                        panel.draw.setLine(false);
                    }
                    panel.draw.setRectangle(r);

                    if(panel.draw.getShape().equals("Pencil")){
                        int width = panel.image.getCurrentImage().getWidth();
                        int height = panel.image.getCurrentImage().getHeight();
                        if(x1<0)x1=0;
                        if(y1<0)y1=0;
                        if(x1>width)x1=width;
                        if(y1>height)y1=height;
                        Point p = new Point(x1,y1);
                        panel.draw.addPoint(p);
                    }

                    panel.repaint();
                    panel.getParent().revalidate();
                }
            }

            public void mouseReleased(MouseEvent e) {
                if (drawing && hasImage && panel.selected == null) {
                    if (panel.draw.getColour() == null) panel.draw.setColour(Color.WHITE);
                    panel.getImage().apply(new Draw2(panel.draw.getRectangle(), panel.draw.getColour(),
                            panel.draw.getShape(), panel.draw.getFill(), panel.draw.getLine(), panel.draw.getDrawn()));
                            
                    panel.draw.setRectangle(null);
                    panel.repaint();
                    panel.getParent().revalidate();
                }
            }
        }
    }
}
