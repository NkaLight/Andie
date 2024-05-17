package cosc202.andie;

import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.image.*;
import java.awt.Rectangle;
import java.awt.Color;
import java.util.ArrayList;

public class Draw2 implements ImageOperation, java.io.Serializable {

    private Rectangle rectangle;
    private Color colour;
    private String shape;
    private boolean fill = false;
    private boolean line;
    private ArrayList<Point> points;
    
    Draw2(Rectangle rectangle, Color colour, String shape, boolean fill, boolean line, ArrayList<Point> points){

        this.rectangle = rectangle;
        this.colour = colour;
        this.shape=shape;
        this.fill=fill;
        this.line = line;
        this.points = points;

    }
    
    public BufferedImage apply(BufferedImage input){
        Graphics2D g2 = input.createGraphics();
        if(rectangle!=null&&colour!=null&&shape!=null){
            int x = (int)rectangle.getX();
            int y = (int)rectangle.getY();
            int width = (int)rectangle.getWidth();
            int height = (int)rectangle.getHeight();
            g2.setColor(colour);

            /** If the draw shape selected is a rectangle **/
            if(shape.equals("Rectangle")){

                /** If fill is selected, draw and fill the rectangle **/
                if(fill) g2.fillRect(x,y,width,height);
                /** If fill is unselected, draw the rectangle without filling **/
                else if(!fill) g2.drawRect(x,y,width,height);

            }
            
            /** If the draw shape selected is an oval **/
            else if(shape.equals("Oval")){

                /** If fill is selected, draw and fill the oval **/
                if(fill) g2.fillOval(x,y,width,height);
                /** If fill is unselected, draw the oval without filling **/
                else if(!fill) g2.drawOval(x,y,width,height);

            }
            
            /** If the draw shape selected is a line **/
            else if(shape.equals("Line")){

                /** If  is selected, just draw the line **/
                if(line) g2.drawLine(x, y, x + width, y + height);
                /** If fill is unselected, draw the line **/
                else if(!line) g2.drawLine(x + width, y, x, y + height);

            }
            
            /** If the draw shape selected is the pencil tool **/
            else if(shape.equals("Pencil")){

                for(int i = 1; i < points.size(); i++){
                    Point a = points.get(i-1);
                    Point b = points.get(i);
                    g2.drawLine((int)a.getX(),(int)a.getY(),(int)(b.getX()),(int)(b.getY()));

                }

            }
        }
        return input;
    }
}
