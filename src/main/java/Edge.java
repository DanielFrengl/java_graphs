import java.awt.*;

public class Edge {

    protected int stroke;
    protected Color color;
    protected Vertex v1, v2;

    public Edge(Vertex v1, Vertex v2, Color color, int stroke) {
        this.v1 = v1;
        this.v2 = v2;
        this.color = color;
        this.stroke = stroke;
    }

    @Override
    public String toString() {
        return v1.toString() + " - " + v2.toString();
    }

    public void draw(Graphics g) {
        g.setColor(color);
        Graphics2D g2 = (Graphics2D) g;
        g2.setStroke(new BasicStroke(stroke));
        Point p1 = v1.getCoord();
        Point p2 = v2.getCoord();
        g2.drawLine(p1.x, p1.y, p2.x, p2.y);
    }
}
