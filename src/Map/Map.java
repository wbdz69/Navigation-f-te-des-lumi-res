/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Map;

import Back.MyFile;
import Back.MyPoint;
import java.awt.Point;
import java.util.ArrayList;
import javax.swing.JFrame;
import org.jxmapviewer.viewer.GeoPosition;
import waypoint.EventWaypoint;


/**
 *
 * @author p2405282
 */
public interface Map{
    public void loadWaypoint(MyFile file);
    public void loadWaypoint(MyFile file, Boolean keepPoint);
    public ArrayList<MyPoint> getArrayListPoint();
    public void addWaypoint(MyPoint point) ;
    public void initWaypoint();
    public void clearAllWaypoint();
    public void clearWaypoint(String name);
    public void addRandomWaypoint(int nbPoints);
    public void drawLineBetweenPoints(ArrayList<MyPoint> points); // utiliser ? ou une interface commune
    public javax.swing.JComponent getMapViewer(); // pour afficher dans l’interface
    public void setSuppressionMode(boolean suppressionMode);
    void repaint();
    public GeoPosition convertPointToGeo(Point point);
    public EventWaypoint getEvent();
}
