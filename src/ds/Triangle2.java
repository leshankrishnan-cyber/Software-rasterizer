package ds;

public class Triangle2 {

    public Point2[] p = new Point2[3];
    public Point2 u;
    public Point2 l;
    public int colorOf;

    public Triangle2(Point2 a, Point2 b, Point2 c, int colorOf) {
        this.p[0] = a;
        this.p[1] = b;
        this.p[2] = c;
        this.colorOf = colorOf;
        u = new Point2(Math.max(p[0].x, Math.max(p[1].x, p[2].x)), Math.max(p[0].y, Math.max(p[1].y, p[2].y)));
        l = new Point2(Math.min(p[0].x, Math.min(p[1].x, p[2].x)), Math.min(p[0].y, Math.min(p[1].y, p[2].y)));
    }

    public boolean checkIfInside(Point2 k) {

        boolean d1 = sign(k, p[0], p[1]);
        boolean d2 = sign(k, p[1], p[2]);
        boolean d3 = sign(k, p[2], p[0]);

        return (d1 && d2 && d3)||((!d1) && (!d2) && (!d3));
        //return (d1 && d2 && d3);
    }

    public void recalculateBounds() {
        u = new Point2(Math.max(p[0].x, Math.max(p[1].x, p[2].x)), Math.max(p[0].y, Math.max(p[1].y, p[2].y)));
        l = new Point2(Math.min(p[0].x, Math.min(p[1].x, p[2].x)), Math.min(p[0].y, Math.min(p[1].y, p[2].y)));
    }

    private boolean sign(Point2 P1, Point2 P2, Point2 P3) {

        return ((P1.x - P3.x) * (P2.y - P3.y) - (P2.x - P3.x) * (P1.y - P3.y)) >= 0;
    }

    public float area() {
        return Math.abs((p[0].x * (p[1].y - p[2].y) + p[1].x * (p[2].y - p[0].y) + p[2].x * (p[0].y - p[1].y)) / 2);
    }
}
