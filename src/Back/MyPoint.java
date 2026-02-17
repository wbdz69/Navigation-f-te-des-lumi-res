
package Back;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import javax.swing.JButton;
import org.jxmapviewer.viewer.DefaultWaypoint;
import org.jxmapviewer.viewer.GeoPosition;
import waypoint.ButtonWaypoint;
import waypoint.EventWaypoint;

public class MyPoint extends DefaultWaypoint {
    protected double x, y;
    protected String name;
    private JButton button;

    public MyPoint(double x, double y, String name, EventWaypoint event) {
        super(new GeoPosition(x, y)); // DefaultWaypoint needs GeoPosition
        this.x = x;
        this.y = y;
        this.name = name;
        
        initButton(event);
    }

    private void initButton(EventWaypoint event) {
        button = new ButtonWaypoint();
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent ae) {
                event.selected(MyPoint.this);
            }
        });
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public String getName() {
        return name;
    }

    public JButton getButton() {
        return button;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setButton(JButton button) {
        this.button = button;
    }

    public String toString() {
        return name + " (" + x + ", " + y + ")";
    }

    public GeoPosition toGeoPosition() {
        return new GeoPosition(x, y);
    }

    public double calcDistance(MyPoint p) {
        // Euclidean distance for example
        double dx = this.x - p.x;
        double dy = this.y - p.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
    public static double calcDistancePath(ArrayList<MyPoint> list){
        double result = 0;
        for(int i = 0;i<list.size()-1;i++){
            result+=list.get(i).calcDistance(list.get(i+1));
        }
        return result;
    }
    public static double calcWalkingTime(double distance){
        return distance/4*60;                                  //nombre d'heure de marcheavec une moyenne de 4km/h
    }
}