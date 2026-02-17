/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Map;

import InterfaceGraphique.MyInterface;
import Back.MyFile;
import Back.MyPoint;
import Back.EuclideanPoint;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.*;
import waypoint.EventWaypoint;

public class EucliMap extends JFrame implements Map {

    private EventWaypoint event;
    private ArrayList<MyPoint> waypoints = new ArrayList<>();
    private JPanel canvas;
    private JButton btZoomIn, btZoomOut;
    private boolean suppressionMode = false;
    private boolean drawLines = false;
    private double maxX;
    private double maxY;
    private double manualMaxX = -1;
    private double manualMaxY = -1;

    public EucliMap() {
        canvas = new JPanel() {

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;

                int width = getWidth();
                int height = getHeight();
                int margin = 50;

                if (manualMaxX > 0 && manualMaxY > 0) {
                    maxX = manualMaxX;
                    maxY = manualMaxY;
                } else {
                    double actualMaxX = 0;
                    double actualMaxY = 0;
                    for (MyPoint point : waypoints) {
                        if (point.getX() > actualMaxX) {
                            actualMaxX = point.getX();
                        }
                        if (point.getY() > actualMaxY) {
                            actualMaxY = point.getY();
                        }
                    }
                    maxX = actualMaxX;
                    maxY = actualMaxY;
                }

                // Dessin de la grille
                g2d.setColor(Color.LIGHT_GRAY);
                for (int i = 0; i <= 10; i++) {
                    int x = margin + (int) ((width - 2 * margin) * i / 10.0);
                    int y = height - margin - (int) ((height - 2 * margin) * i / 10.0);
                    g2d.drawLine(x, margin, x, height - margin);
                    g2d.drawLine(margin, y, width - margin, y);
                }

                g2d.setColor(Color.BLACK);
                g2d.drawLine(margin, margin, margin, height - margin);
                g2d.drawLine(margin, height - margin, width - margin, height - margin);

                for (int i = 0; i <= 10; i++) {
                    int x = margin + (int) ((width - 2 * margin) * i / 10.0);
                    int y = height - margin - (int) ((height - 2 * margin) * i / 10.0);
                    String labelX = String.valueOf((int) (maxX * i / 10.0));
                    String labelY = String.valueOf((int) (maxY * i / 10.0));
                    g2d.drawString(labelX, x - 15, height - margin + 20);
                    g2d.drawString(labelY, margin - 40, y + 5);
                }

                // Dessin des points
                g2d.setColor(Color.RED);
                for (MyPoint point : waypoints) {
                    double normX = point.getX() / maxX;
                    double normY = point.getY() / maxY;
                    int x = margin + (int) (normX * (width - 2 * margin));
                    int y = height - margin - (int) (normY * (height - 2 * margin));
                    g2d.fillOval(x - 4, y - 4, 8, 8);
                }

                // Dessin des lignes si activé
                if (drawLines) {
                    g2d.setColor(Color.BLUE);
                    for (int i = 0; i < waypoints.size() - 1; i++) {
                        Point p1 = convertToScreenPoint(waypoints.get(i), width, height, margin);
                        Point p2 = convertToScreenPoint(waypoints.get(i + 1), width, height, margin);
                        g2d.drawLine(p1.x, p1.y, p2.x, p2.y);
                    }
                }
            }
        };

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottomPanel.setBackground(Color.white);

        btZoomIn = new JButton("+");
        btZoomIn.setBackground(Color.BLACK);
        btZoomIn.setForeground(Color.WHITE);
        btZoomIn.setOpaque(true);
        btZoomIn.setBorderPainted(false);
        btZoomOut = new JButton("-");
        btZoomOut.setBackground(Color.BLACK);
        btZoomOut.setForeground(Color.WHITE);
        btZoomOut.setOpaque(true);
        btZoomOut.setBorderPainted(false);

        bottomPanel.add(btZoomIn);
        bottomPanel.add(btZoomOut);

        canvas.add(bottomPanel);
        canvas.setBackground(Color.WHITE);

        this.add(canvas, BorderLayout.CENTER);

        this.setSize(800, 600);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        initListener();

    }

    void initListener() {
        btZoomIn.addActionListener((e) -> {
            if (manualMaxX < 0 || manualMaxY < 0) {
                manualMaxX = maxX + 1000;
                manualMaxY = maxY + 1000;
            } else {
                manualMaxX += 1000;
                manualMaxY += 1000;
            }
            canvas.repaint();
        });

        btZoomOut.addActionListener((e) -> {
            if (manualMaxX > 100 && manualMaxY > 100) {
                manualMaxX -= 1000;
                manualMaxY -= 1000;
            }
            canvas.repaint();
        });

        canvas.addMouseMotionListener(new MouseMotionAdapter() {
            JWindow infoWindow = null;
            MyPoint lastHovered = null;

            @Override
            public void mouseMoved(MouseEvent e) {
                int mouseX = e.getX();
                int mouseY = e.getY();

                MyPoint closestPoint = null;
                double minDist = 10;  // rayon de détection (pixels)

                for (MyPoint point : waypoints) {
                    Point screenPoint = convertToScreenPoint(point, canvas.getWidth(), canvas.getHeight(), 50);
                    double dx = screenPoint.x - mouseX;
                    double dy = screenPoint.y - mouseY;
                    double distance = Math.sqrt(dx * dx + dy * dy);

                    if (distance <= minDist) {
                        closestPoint = point;
                        break;
                    }
                }

                if (closestPoint != null) {
                    if (lastHovered == closestPoint) {
                        return;  // même point, ne rien faire
                    }
                    lastHovered = closestPoint;

                    if (infoWindow != null) {
                        infoWindow.dispose();
                    }

                    infoWindow = new JWindow();
                    JLabel label = new JLabel("<html>ID : " + closestPoint.getName() + "<br>Coord : " + closestPoint.getPosition() + "</html>");
                    label.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                    label.setBackground(Color.WHITE);
                    label.setOpaque(true);
                    infoWindow.getContentPane().add(label);
                    infoWindow.pack();

                    Point canvasLocation = canvas.getLocationOnScreen();
                    infoWindow.setLocation(canvasLocation.x + mouseX + 15, canvasLocation.y + mouseY - infoWindow.getHeight() - 5);
                    infoWindow.setVisible(true);
                } else {
                    if (infoWindow != null) {
                        infoWindow.dispose();
                        infoWindow = null;
                    }
                    lastHovered = null;
                }
            }
        });

    }

    @Override

    public JComponent getMapViewer() {
        return canvas;
    }

    @Override
    public void addWaypoint(MyPoint wp) {
        waypoints.add(wp);
        canvas.repaint();
    }

    @Override
    public void initWaypoint() {
        this.removeAll();
        this.setLayout(null);

        for (MyPoint point : waypoints) {
            JButton btn = point.getButton();
            this.add(btn);
        }

        this.repaint();
    }

    @Override
    public void clearAllWaypoint() {
        waypoints.clear();
        canvas.repaint();
    }

    @Override
    public void loadWaypoint(MyFile file) {
        waypoints = file.getListePoints();
        canvas.repaint();
    }

    public void loadWaypoint(MyFile file, Boolean keepPoint) {
        if (keepPoint) {
            for (MyPoint point : file.getListePoints()) {
                waypoints.add(point);
            }
        }
        canvas.repaint();
    }

    @Override
    public ArrayList<MyPoint> getArrayListPoint() {
        return waypoints;
    }

    @Override
    public void clearWaypoint(String name) {
        waypoints.removeIf(p -> p.getName().equals(name));
        canvas.repaint();
    }

    @Override
    public void addRandomWaypoint(int nbPoints) {
        Random rand = new Random();
        int width = canvas.getWidth();
        int height = canvas.getHeight();
        for (int i = 0; i < nbPoints; i++) {
            int x = rand.nextInt(width - 20) + 10;
            int y = rand.nextInt(height - 20) + 10;
            MyPoint point = new EuclideanPoint(x, y, + (i + 1)+" : Random" , event);
            waypoints.add(point);
        }
        canvas.repaint();
    }

    @Override
    public void drawLineBetweenPoints(ArrayList<MyPoint> positions) {
        this.waypoints = positions;
        canvas.repaint();
    }

    @Override
    public void setSuppressionMode(boolean suppressionMode) {
        this.suppressionMode = suppressionMode;
    }

    @Override
    public org.jxmapviewer.viewer.GeoPosition convertPointToGeo(Point point) {
        throw new UnsupportedOperationException("convertPointToGeo n'est pas applicable pour une carte euclidienne.");
    }

    public JPanel getPanel() {
        return this.canvas;
    }

    public void enableDrawingLines() {
        this.drawLines = true;
        canvas.repaint();
    }

    @Override
    public EventWaypoint getEvent() {
        if (event == null) {
            event = new EventWaypoint() {
                private JWindow infoPoint;

                @Override
                public void selected(MyPoint waypoint) {
                    if (suppressionMode) {
                        return;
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

                    try {
                        Point location = waypoint.getButton().getLocationOnScreen();
                        infoPoint.setLocation(location.x + 15, location.y - infoPoint.getHeight() - 5);
                        infoPoint.setVisible(true);
                    } catch (IllegalComponentStateException ex) {
                        // Bouton non encore affiché
                    }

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
        return event;
    }

    private Point convertToScreenPoint(MyPoint point, int panelWidth, int panelHeight, int margin) {
        double ratioX = point.getX() / maxX;
        double ratioY = point.getY() / maxY;

        int screenX = margin + (int) (ratioX * (panelWidth - 2 * margin));
        int screenY = panelHeight - margin - (int) (ratioY * (panelHeight - 2 * margin));

        return new Point(screenX, screenY);
    }

    public double getMaxX() {
        return maxX;
    }

    public double getMaxY() {
        return maxY;
    }

}
