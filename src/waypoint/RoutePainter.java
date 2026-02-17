package waypoint ;


import org.jxmapviewer.viewer.GeoPosition;
import org.jxmapviewer.viewer.TileFactory;
import org.jxmapviewer.viewer.TileFactoryInfo;
import org.jxmapviewer.viewer.GeoPosition;
import org.jxmapviewer.painter.Painter;

import java.awt.*;
import java.awt.geom.Point2D;
import java.util.List;
import org.jxmapviewer.JXMapViewer;
import Map.Map;

public class RoutePainter implements Painter<JXMapViewer> {
    private final List<GeoPosition> track;

    public RoutePainter(List<GeoPosition> track) {
        this.track = track;
    }

    @Override
    public void paint(Graphics2D g, JXMapViewer map, int width, int height) {
        g = (Graphics2D) g.create();

        Rectangle rect = map.getViewportBounds();
        g.translate(-rect.x, -rect.y);

        g.setColor(Color.BLUE);
        g.setStroke(new BasicStroke(3));

        TileFactory tf = map.getTileFactory();
        Point2D prevPt = null;
        
        for (GeoPosition gp : track) {
            Point2D pt = tf.geoToPixel(gp, map.getZoom());
            if (prevPt != null) {
                g.drawLine((int) prevPt.getX(), (int) prevPt.getY(), (int) pt.getX(), (int) pt.getY());
            }
            prevPt = pt;
        }

        g.dispose();
    }
}
