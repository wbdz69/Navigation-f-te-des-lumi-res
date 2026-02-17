package Back;

import java.awt.Point;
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
public class GeoPoint extends MyPoint {

    public GeoPoint(double latitude, double longitude,String Name, EventWaypoint event) {
        super(latitude,longitude,Name, event);
    }
    public GeoPoint(Point point,String Name, EventWaypoint event) {
        super(point.getX(),point.getY(),Name, event);
    }

    public double calcDistance(MyPoint p) {
        if (!(p instanceof GeoPoint)) {
            throw new IllegalArgumentException("Incompatible point type.");
        }
        //obtaining coordinates in degrees, minutes
        double p1LatitudeDegree = (int)this.x;
        double p1LatitudeMinutes = (int) ((this.x*100)%100);
        double p1LongitudeDegree = (int)this.y;
        double p1LongitudeMinutes = (int) ((this.y*100)%100);
        
        double p2LatitudeDegree = (int)p.getX();
        double p2LatitudeMinutes = (int) ((p.getX()*100)%100);
        double p2LongitudeDegree = (int)p.getY();
        double p2LongitudeMinutes = (int) ((p.getY()*100)%100);
        
        //converts these values ​​to decimal degrees and then converts the decimal degrees to radians
        double lat1 =(p1LatitudeDegree+(p1LatitudeMinutes/60))*Math.PI/180;
        double lon1 =(p1LongitudeDegree+(p1LongitudeMinutes/60))*Math.PI/180;
        double lat2 =(p2LatitudeDegree+(p2LatitudeMinutes/60))*Math.PI/180;
        double lon2 =(p2LongitudeDegree+(p2LongitudeMinutes/60))*Math.PI/180;
        
        //formula for the distance between two points
        double result = 6378.0 * Math.acos(Math.sin(lat1) * Math.sin(lat2) + Math.cos(lat1) * Math.cos(lat2) * Math.cos(lon1 - lon2));
        
        return result;
    }
    public GeoPosition toGeoPosition(){
        return new GeoPosition(x, y);
    }
}

