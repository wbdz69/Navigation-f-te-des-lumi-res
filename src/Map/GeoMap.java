package Map;

import InterfaceGraphique.Home;
import InterfaceGraphique.MyInterface;
import Back.GeoPoint;
import Back.MyPoint;
import Back.MyFile;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JWindow;
import javax.swing.event.MouseInputListener;
import org.jxmapviewer.JXMapViewer;
import org.jxmapviewer.OSMTileFactoryInfo;
import org.jxmapviewer.VirtualEarthTileFactoryInfo;
import org.jxmapviewer.input.PanMouseInputListener;
import org.jxmapviewer.input.ZoomMouseWheelListenerCenter;
import org.jxmapviewer.painter.CompoundPainter;
import org.jxmapviewer.painter.Painter;
import org.jxmapviewer.viewer.DefaultTileFactory;
import org.jxmapviewer.viewer.GeoPosition;
import org.jxmapviewer.viewer.TileFactory;
import org.jxmapviewer.viewer.TileFactoryInfo;
import org.jxmapviewer.viewer.WaypointPainter;
import waypoint.EventWaypoint;
import waypoint.RoutePainter;
import waypoint.WaypointRender;

public class GeoMap extends JFrame implements Map {

    /**
     * Creates new form main
     */
    private ArrayList<MyPoint> waypoint = new ArrayList<>();
    private EventWaypoint event;
    private boolean suppressionMode = false ;
   

    public void setSuppressionMode(boolean suppressionMode) {
        this.suppressionMode = suppressionMode;
    }
    public void repaint() {
        super.repaint();
    }
    public GeoMap() {
        
        initComponents();
        init();
        //initComponent();
    }


    public JXMapViewer getMapViewer() {
       
        return jXMapViewer;
    }

    public Set<MyPoint> getHashWaypointList() {
        return new HashSet<>(waypoint);
    }

    public ArrayList<MyPoint> getArrayListPoint() {
        return waypoint;
    }

    public void updatePainters(RoutePainter routePainter) {
        WaypointPainter<MyPoint> waypointPainter = new WaypointRender();
        waypointPainter.setWaypoints(getHashWaypointList());

        ArrayList<Painter<JXMapViewer>> painters = new ArrayList<>();
        painters.add(routePainter);
        painters.add(waypointPainter);

        CompoundPainter<JXMapViewer> compoundPainter = new CompoundPainter<>(painters);
        jXMapViewer.setOverlayPainter(compoundPainter);
    }

    public void drawLineBetweenPoints(ArrayList<MyPoint> points) {
        ArrayList<GeoPosition> positions = new ArrayList<GeoPosition>();
        for(MyPoint point:points)
            positions.add(point.getPosition());
        RoutePainter routePainter = new RoutePainter(positions);
        updatePainters(routePainter);
    }

    public void init() {
        TileFactoryInfo info = new OSMTileFactoryInfo();
        DefaultTileFactory tileFactory = new DefaultTileFactory(info);
        jXMapViewer.setTileFactory(tileFactory);
        GeoPosition geo = new GeoPosition(45.757474, 4.833163);
        jXMapViewer.setAddressLocation(geo);
        jXMapViewer.setZoom(15);

        MouseInputListener mm = new PanMouseInputListener(jXMapViewer);
        jXMapViewer.addMouseListener(mm);
        jXMapViewer.addMouseMotionListener(mm);
        jXMapViewer.addMouseWheelListener(new ZoomMouseWheelListenerCenter(jXMapViewer));
        event = getEvent();

    }

    public void addWaypoint(MyPoint wp) {
        for (MyPoint d : waypoint) {
            jXMapViewer.remove(d.getButton());
        }
        waypoint.add(wp);
        initWaypoint();
    }

    public void initWaypoint() {
        WaypointPainter<MyPoint> wp = new WaypointRender();
        wp.setWaypoints(getHashWaypointList());
        jXMapViewer.setOverlayPainter(wp);
        for (MyPoint d : waypoint) {
            jXMapViewer.add(d.getButton());
        }
    }

    public void clearAllWaypoint() {
        for (MyPoint d : waypoint) {
            jXMapViewer.remove(d.getButton());
        }
        waypoint.clear();
        initWaypoint();
    }

    public void clearWaypoint(String name) {
        MyPoint toRemove = null;
        int i;
        boolean trouve = false;
        for (i = 0; i < waypoint.size() && trouve == false; i++) {
            if (waypoint.get(i).getName().equals(name)) {
                trouve = true;
                jXMapViewer.remove(waypoint.get(i).getButton());
                toRemove = waypoint.get(i);
            }
        }
        if (toRemove != null) {
            waypoint.remove(toRemove);
        }
        initWaypoint();
    }

    public EventWaypoint getEvent() {
        return new EventWaypoint() {
            private JWindow infoPoint;

            @Override
            public void selected(MyPoint waypoint) {
                if(suppressionMode==true){
                    return ;
                }
                if (infoPoint != null) {
                    infoPoint.dispose();
                }
                infoPoint = new JWindow();
                JLabel label = new JLabel("<html>ID : " + waypoint.getName() + "<br>Coord : " + waypoint.getPosition() + "</html>");
                label.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                label.setBackground(Color.WHITE);
                label.setOpaque(true);
                infoPoint.getContentPane().add(label);
                infoPoint.pack();

                Point location = waypoint.getButton().getLocationOnScreen();
                infoPoint.setLocation(location.x + 15, location.y - infoPoint.getHeight() - 5);
                infoPoint.setVisible(true);

                waypoint.getButton().addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseExited(MouseEvent e) {
                        if (infoPoint != null) {
                            infoPoint.setVisible(false);
                            infoPoint.dispose();
                            infoPoint = null;
                        }
                        waypoint.getButton().removeMouseListener(this);
                    }
                });
            }
        };
    }

    public void loadWaypoint(MyFile file) {
        waypoint = file.getListePoints();
    }
    public void loadWaypoint(MyFile file, Boolean keepPoint){
        if(keepPoint)
            for(MyPoint point : file.getListePoints())
                waypoint.add(point);
    }

    public void addRandomWaypoint(int nbPoints) {
        for (int i = 0; i < nbPoints; i++) {
            double x = -85.0511 + Math.random() * (2 * 85.0511); 
            double y = -180 + Math.random() * 360;
            waypoint.add(new GeoPoint(x,y,(i + 1) + " : Random", event));
        }
        initWaypoint();
    }

    public GeoPosition convertPointToGeo(Point point) {
        return jXMapViewer.getTileFactory().pixelToGeo(
                new Point2D.Double(point.getX() + jXMapViewer.getCenter().getX() - jXMapViewer.getWidth() / 2,
                        point.getY() + jXMapViewer.getCenter().getY() - jXMapViewer.getHeight() / 2),
                jXMapViewer.getZoom()
        );
    }
    
    // </editor-fold>

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jXMapViewer = new org.jxmapviewer.JXMapViewer();
        zoomIn = new javax.swing.JButton();
        zoomOut = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        zoomIn.setText("+");
        zoomIn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                zoomInActionPerformed(evt);
            }
        });

        zoomOut.setText("-");
        zoomOut.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                zoomOutActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jXMapViewerLayout = new javax.swing.GroupLayout(jXMapViewer);
        jXMapViewer.setLayout(jXMapViewerLayout);
        jXMapViewerLayout.setHorizontalGroup(
            jXMapViewerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jXMapViewerLayout.createSequentialGroup()
                .addGap(0, 996, Short.MAX_VALUE)
                .addGroup(jXMapViewerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(zoomIn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(zoomOut, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        jXMapViewerLayout.setVerticalGroup(
            jXMapViewerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jXMapViewerLayout.createSequentialGroup()
                .addContainerGap(450, Short.MAX_VALUE)
                .addComponent(zoomIn)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(zoomOut)
                .addGap(28, 28, 28))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jXMapViewer, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jXMapViewer, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void zoomInActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_zoomInActionPerformed
        int currentZoom = jXMapViewer.getZoom();
        jXMapViewer.setZoom(currentZoom - 1);
    }//GEN-LAST:event_zoomInActionPerformed

    private void zoomOutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_zoomOutActionPerformed
        int currentZoom = jXMapViewer.getZoom();
        jXMapViewer.setZoom(currentZoom + 1);
    }//GEN-LAST:event_zoomOutActionPerformed

    /**
     * @param args the command line arguments
     */
    // </editor-fold>                        
    /**
     * @param args the command line arguments
     */

    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private org.jxmapviewer.JXMapViewer jXMapViewer;
    private javax.swing.JButton zoomIn;
    private javax.swing.JButton zoomOut;
    // End of variables declaration//GEN-END:variables

}