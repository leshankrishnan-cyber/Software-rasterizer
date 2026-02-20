package ds;

public class Point2 {

    public float x;
    public float y;

    public Point2(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public Point2 add(Point2 b) {
        return new Point2(x + b.x, y + b.y);
    }
}
