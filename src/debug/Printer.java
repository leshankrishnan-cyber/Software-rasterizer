package debug;

import ds.*;

public class Printer {

    public void printit(Triangle2 obj) {
        System.out.println("(" + obj.p[0].x + "," + obj.p[0].y + ")");
        System.out.println("(" + obj.p[1].x + "," + obj.p[1].y + ")");
        System.out.println("(" + obj.p[2].x + "," + obj.p[2].y + ")");
    }

    public void printit(Triangle3 obj) {
        System.out.println("(" + obj.p[0].x + "," + obj.p[0].y + "," + obj.p[0].z + ")");
        System.out.println("(" + obj.p[1].x + "," + obj.p[1].y + "," + obj.p[1].z + ")");
        System.out.println("(" + obj.p[2].x + "," + obj.p[2].y + "," + obj.p[2].z + ")");
    }

    public void printit(Triangle2[] obj) {
        for (Triangle2 k : obj) {
            printit(k);
            System.out.println();
        }
    }

    public void printit(Point2 obj) {
        System.out.println("(" + obj.x + "," + obj.y + ")");
    }

    public void printit(Point3 obj) {
        System.out.print("(" + obj.x + "," + obj.y + "," + obj.z + "),");
    }
}
