package Back;


import java.util.ArrayList;
import org.jxmapviewer.viewer.GeoPosition;
import waypoint.EventWaypoint;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author alexy
 */
public class EuclideanPoint extends MyPoint {

    public EuclideanPoint(double x, double y,String Name, EventWaypoint event) {
        super(x,y,Name, event);
    }

    public double calcDistance(MyPoint p) {
        if (!(p instanceof EuclideanPoint)) {
            throw new IllegalArgumentException("Incompatible point type.");
        }
        //formula for calculating the distance between two points
        double dx = this.x - p.getX();
        double dy = this.y - p.getY();
        double result = Math.sqrt(dx * dx + dy * dy);
        
        return result;
    }
    
 /*   public static ArrayList<MyPoint> randomPoint(int nbPoint){
        ArrayList<MyPoint> points = new ArrayList<MyPoint>();
        int x;
        int y;
        for(int i = 0;i<nbPoint;i++){
            x = (int)(Math.random()*400);
            y = (int)(Math.random()*400);
            points.add(new EuclideanPoint(x,y,i+": Random Point", event));
        }
        return points;
    }*/
    public GeoPosition toGeoPosition(){
        return new GeoPosition(x, y);
    }
}
