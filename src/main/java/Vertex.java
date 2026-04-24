import javax.swing.*;
import java.awt.*;

public class Vertex {

    protected Point coord;
    protected Color color;
    int radius;
    protected JLabel label;

    public Vertex() {

    }

    public Vertex(int sx, int sy, Color color, int radius) {
        this.coord = new Point(sx, sy);
        this.color = color;
        this.radius = radius;
    }


    public String toString() {
        if (label != null) {
            return "Vertex (" + label.getText() + ")";
        }
        return "Vertex";
    }

    public boolean over(int x, int y){
        int sx = coord.x;
        int sy = coord.y;
        return (x-sx)*(x-sx) + (y-sy)*(y-sy) <= radius*radius;
    }

    public int getRadius() {
        return radius;
    }

    public int setRadius(int radius) {
        return this.radius = radius;
    }

    public Point getCoord() {
        return coord;
    }

    public void setCoords(Point coord) {
        this.coord = coord;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }



    public void draw(Graphics g){
        g.setColor(Color.WHITE);
        g.fillOval(coord.x-radius, coord.y-radius, radius*2, radius*2);
        g.setColor(color);
        g.drawOval(coord.x-radius, coord.y-radius, radius*2, radius*2);
    }

    public void setLabel(JLabel label) {
        this.label = label;
    }

    public JLabel getLabel() {
        return label;
    }

    public void move(int dx, int dy){
        coord.setLocation(dx, dy);
        if (label != null) {
            label.setLocation(dx - 50, dy - 10);
        }
    }
}
