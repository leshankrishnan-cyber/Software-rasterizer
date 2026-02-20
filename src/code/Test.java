package code;



import ds.Point3;
import ds.Triangle3;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Test {

    
    public int parseindex(String x)
    {
        int i=0;
        while(x.charAt(i)!='/')
        {
            i++;
        }
        return Integer.parseInt(x.substring(0,i));
    }
    public List<Triangle3> readDataFromFile (String fn) {
        List<Point3> vertex_points = new ArrayList<>();
        List<Triangle3> obj = new ArrayList<>();
    

        try (Scanner sc = new Scanner(new File("C:\\Users\\lesha\\Desktop\\coding\\software rasterizer\\src\\objects\\"+fn+".txt"))) {
            while (sc.hasNextLine()) {
                String data = sc.next();
                switch (data) {
                    case "v" ->                         {
                            Point3 vertex = new Point3(0, 0, 0);
                            vertex.x = sc.nextFloat();
                            vertex.y = sc.nextFloat();
                            vertex.z = sc.nextFloat();
                            vertex_points.add(vertex);
                        }
                    case "f" ->                         {
                            
                            
                            // int a = parseindex(sc.next());
                            // int b = parseindex(sc.next());
                            // int c = parseindex(sc.next());
                            int b = sc.nextInt();
                            int c = sc.nextInt();
                            int a = sc.nextInt();
                            obj.add(new Triangle3(vertex_points.get(a-1),vertex_points.get(b-1),vertex_points.get(c-1), 0));
                            
                        
                        }
                    default -> sc.next();
                }
                
            }
        } catch (FileNotFoundException ex) {
            System.getLogger(Test.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return obj;
    }
}
