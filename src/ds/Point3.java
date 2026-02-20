package ds;

public class Point3 {

    public float x;
    public float y;
    public float z;

    public Point3(float x, float y, float z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public Point3 add(Point3 b) {
        return new Point3(x + b.x, y + b.y, z + b.z);
    }

    public Point3 sub(Point3 b) {
        return new Point3(x - b.x, y - b.y, z - b.z);
    }

    public float dot(Point3 b) {
        return (b.x) * (x) + (b.y) * (y) + (b.z) * (z);
    }

    public Point3 cross(Point3 b) {
      return new Point3(y*b.z-z*b.y, z*b.x-x*b.z, x*b.y-y*b.x);
   }

    public float mod() {
        return (float) Math.sqrt(x * x + y * y + z * z);
    }

    public Point3 scale(float b) {
        return new Point3(b * x, b * y, b * z);
    }

    public void turn_xy_deg(float degree) {
        float tmp = (float) (degree * Math.PI / 180);
        z += tmp;

    }

    public void turn_z_deg(float degree) {
        float tmp = (float) (degree * Math.PI / 180);
        y += tmp;

    }

    public Point3 toPolar() {
        float r = (float) Math.sqrt(x * x + y * y + z * z);
        float phi = (float) Math.acos(z / Math.sqrt(x * x + y * y + z * z));
        float theta = (float) Math.atan(x / y);
        return new Point3(r, phi, theta);
    }

    public Point3 toCartesian() {
        float X = (float) (x * Math.cos(y) * Math.sin(z));
        float Y = (float) (x * Math.cos(y) * Math.cos(z));
        float Z = (float) (x * Math.sin(y));

        return new Point3(X, Y, Z);
    }
}
