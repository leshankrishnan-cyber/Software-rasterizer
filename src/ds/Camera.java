package ds;

public class Camera {

    public Point3 cam_pos;
    public Point3 cam_angle;
    public float screen_dist;
    public float fov;
    public Point3 horizontalvect;
    public Point3 verticalvect;

    public Camera(Point3 cam_pos, Point3 cam_angle, float screen_dist, float fov) {
        this.cam_angle = cam_angle;
        this.cam_pos = cam_pos;
        this.screen_dist = screen_dist;
        this.fov = fov;
        recalculateBasis();
    }

    /* */
    private void recalculateBasis() {
        Point3 temp = cam_angle.toCartesian();
        float tmp = (float) Math.sqrt(1 - temp.z * temp.z);
        horizontalvect = new Point3((float) (temp.y / (tmp)), (float) (-1 * temp.x / (tmp)), 0f);
        verticalvect = new Point3((-1 * temp.z * temp.x) / tmp, (-1 * temp.z * temp.y) / tmp, tmp);
    }

    //Printer p = new Printer();
    public void turnDown() {
        cam_angle.turn_z_deg(-1);
        recalculateBasis();
    }

    public void turnUp() {
        cam_angle.turn_z_deg(1);
        recalculateBasis();
    }

    public void turnLeft() {
        cam_angle.turn_xy_deg(1);
        recalculateBasis();
    }

    public void turnRight() {
        cam_angle.turn_xy_deg(-1);
        recalculateBasis();
    }

    public void moveBack() {
        cam_pos = cam_pos.sub(cam_angle.toCartesian().scale(0.1f));
        recalculateBasis();
    }

    public void moveFront() {
        cam_pos = cam_pos.add(cam_angle.toCartesian().scale(0.1f));
        recalculateBasis();
    }

    public void moveLeft() {
        cam_pos = cam_pos.add(horizontalvect.scale(0.1f));
        recalculateBasis();
    }

    public void moveRight() {
        cam_pos = cam_pos.sub(horizontalvect.scale(0.1f));
        recalculateBasis();
    }

    public void moveUp() {
        cam_pos = cam_pos.add(verticalvect.scale(0.1f));
        recalculateBasis();
    }

    public void moveDown() {
        cam_pos = cam_pos.sub(verticalvect.scale(0.1f));
        recalculateBasis();

    }
}
