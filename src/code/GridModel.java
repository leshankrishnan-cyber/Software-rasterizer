package code;


import ds.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
//import debug.Printer;

public class GridModel {

    public Camera cam;
    public List<Object3D> all = new ArrayList<>();
    public List<Triangle3> t = new ArrayList<>();
    public Point3 light = new Point3((float)(1/Math.sqrt(3)), (float)(1/Math.sqrt(3)), (float)(1/Math.sqrt(3)));
    public final int WDT = 1920;
    public final int HGT = 1080;
    public final float renderdist = 0.001f;

    public void loadToAll(String s,Point3 center)
    {
        Test test = new Test();
        List<Triangle3> object_storage= test.readDataFromFile(s);
        Triangle3[] obj = new Triangle3[object_storage.size()];
        Random r = new Random();
        for(int i=0;i<object_storage.size();i++)
        {
            obj[i]=object_storage.get(i);
            obj[i].colorOf=r.nextInt(0,0xFFFFFF);
        }
        all.add(new Object3D(obj,center));
    } 

    public final void fillworld() {

        //loadToAll("cube",new Point3(-2f, 0, 0));
        loadToAll("bunny",new Point3(0, 0, 0));
        //loadToAll("bunny",new Point3(-4, 0, 0));
       // all.get(0).fix();
        
        

    }

    public GridModel() {
        cam = new Camera(new Point3(2f, 0f, 0f),
                new Point3(1f, 3.75f, 0.8f), 30.0f, 60);
        fillworld();
        update();
    }

    public final void update() {
        t.clear();

        for (Object3D obj : all) {
            for (Triangle3 tri : obj.object) {
                t.add(convertToScreenSpace_perspective(tri));
            }
        }
        
        
    }

    public Triangle3 convertToScreenSpace_perspective(Triangle3 tri) {
        int temr = (int)(255*(tri.normal.dot(light)));
        int temg = (int)(26*(tri.normal.dot(light)));
        int temb = (int)(255*(tri.normal.dot(light)));
        int shade = (temr<<16)+(temg<<8)+temb;
        shade=-shade;
        shade=(shade<0?0:shade);
        
        Triangle3 ans = new Triangle3(new Point3(0f, 0f, 0f), new Point3(0f, 0f, 0f), new Point3(0f, 0f, 0f), shade);
        Point3 tmp_cam = cam.cam_angle.toCartesian();
        for (int j = 0; j < 3; j++) {
            float d = tmp_cam.dot(tri.p[j].sub(cam.cam_pos.add(tmp_cam)));
            
            float k = ((tmp_cam).dot(tmp_cam)) / (tmp_cam.dot(cam.cam_pos.sub(tri.p[j])));
            Point3 tmp = cam.cam_pos.sub(tri.p[j]).scale(cam.screen_dist * k).add(tmp_cam.scale(cam.screen_dist));
            tmp = tmp.scale((float) Math.tan(cam.fov / 2) * 2);
            ans.p[j] = new Point3((tmp.dot(cam.horizontalvect) + WDT / 2), (tmp.dot(cam.verticalvect) + HGT / 2), d);

        }
       if((Math.abs(ans.p[0].z)<renderdist)||(Math.abs(ans.p[1].z)<renderdist)||(Math.abs(ans.p[2].z)<renderdist))ans=new Triangle3(new Point3(0, 0, 100), new Point3(0, 0, 100), new Point3(0, 0, 100), 0);
        return ans;
    }
}
