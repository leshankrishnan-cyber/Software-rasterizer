package ds;

public class Object3D {

    public Triangle3[] object;
    public Point3 lower;
    public Point3 upper;

    public Object3D(Triangle3[] obj,Point3 center) {
        this.object = obj;
        for(Triangle3 t : object)
        {
            for(Point3 q : t.p)
            {
                q.add(center);
            }
        }

    }
    public void fix()
    {
        findBounds();
        scale(50/(upper.sub(lower)).mod());
        
        

    }
    private void scale(float x)
    {
        for(Triangle3 tri : object)
        {
            for(Point3 p : tri.p)
            {
                p=p.scale(x);
            }
        }
    }
    private void findBounds()
    {
        lower = new Point3(Float.MAX_VALUE, Float.MAX_VALUE, Float.MAX_VALUE);
        upper = new Point3(Float.MIN_VALUE, Float.MIN_VALUE, Float.MIN_VALUE);
        for(Triangle3 tri : object)
        {
            for(Point3 p : tri.p)
            {
                upper.x = Math.max(upper.x,p.x);
                upper.y = Math.max(upper.y,p.y);
                upper.z = Math.max(upper.z,p.z);

                lower.x = Math.min(lower.x,p.x);
                lower.y = Math.min(lower.y,p.y);
                lower.z = Math.min(lower.z,p.z);
            }
        }

    } 
    
}
