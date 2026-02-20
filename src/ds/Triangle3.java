package ds;

public class Triangle3 {

    public Point3[] p = new Point3[3];
    public Point3 normal;

    public int colorOf;

    public Triangle3(Point3 a, Point3 b, Point3 c, int colorOf) {
        this.p[0] = a;
        this.p[1] = b;
        this.p[2] = c;
        this.colorOf = colorOf;
        this.normal=(b.sub(c)).cross(a.sub(c));
        this.normal=normal.scale(1/normal.mod());
    }

    public Triangle3(Point3 a, Point3 b, Point3 c, int colorOf,Point3 normal) {
        this.p[0] = a;
        this.p[1] = b;
        this.p[2] = c;
        this.colorOf = colorOf;
        this.normal=normal;
    }

    public float findDepth(int x, int y) {
        Triangle2 P0 = new Triangle2(new Point2(x, y), new Point2(p[1].x, p[1].y), new Point2(p[2].x, p[2].y), 0);
        Triangle2 P1 = new Triangle2(new Point2(x, y), new Point2(p[0].x, p[0].y), new Point2(p[2].x, p[2].y), 0);
        Triangle2 P2 = new Triangle2(new Point2(x, y), new Point2(p[1].x, p[1].y), new Point2(p[0].x, p[0].y), 0);
        Triangle2 P = new Triangle2(new Point2(p[0].x, p[0].y), new Point2(p[1].x, p[1].y), new Point2(p[2].x, p[2].y), 0);
        float ans = (p[0].z * (P0.area()) + p[1].z * (P1.area()) + p[2].z * (P2.area())) / (P.area());
        return ans;
    }
}
