/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package InterfaceGraphique;

import Back.EuclideanPoint;
import Back.GeoPoint;
import Back.Graph;
import Back.MyFile;
import Back.MyPoint;
import Map.EucliMap;
import Map.GeoMap;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.ArrayList;
import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import org.jxmapviewer.JXMapViewer;
import org.jxmapviewer.viewer.GeoPosition;
import Map.Map;
import java.awt.Component;
import java.awt.Container;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.geom.Point2D;
import java.io.File;
import java.io.FilenameFilter;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Comparator;
import java.util.function.Function;
import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.LineBorder;
import waypoint.EventWaypoint;

public class MyInterface extends JFrame {

    private static String directoryPath = "DataTest/";
    private JButton btReset, btSearch, btAddPoint, btClearPoint, btDistanceTableAllPoint,btDistanceTableOnePoint,
            btLaunchAlgo1, btLaunchAlgo2, btLaunchAlgo3, btLaunchAlgo4, btLaunchAlgo5, 
            btRoutePaper, btBack, btQuit;
    private JComboBox cbReadFile;

    private Map map = new GeoMap();
    private EventWaypoint event = map.getEvent();
    private static JPanel eastPanel, panel, globalPanel, searchPanel,loadingPanel, routePaperPanel;
    private JLabel lblSelect, lblAddRandomPoint, lblOtherFonct, lblBestTravel,
            lblOthersTravel, lblTimeAlgo1, lblTimeAlgo2, lblTimeAlgo3, lblTimeAlgo4,
            lblTimeAlgo5, lblKmAlgo1, lblKmAlgo2, lblKmAlgo3, lblKmAlgo4, lblKmAlgo5;
    private JTextField tfAddRandomPoint;
    private Font font = new Font("Overpass", Font.BOLD, 16);
    private JTable distanceTable;
    private JScrollPane scrollPane;
    private static int pointCounter = 1;
    private MouseListener deletePointListener;
    private Alghorithme[] tabAlgo = new Alghorithme[5];

    public MyInterface() {
        super("");
        initComponent();
        initListener();
    }

    void initComponent() {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setLocation(100, 100);
        this.setSize(1280, 750);

        //Instancier les panneaux
        globalPanel = new JPanel(new BorderLayout());

        panel = new JPanel();
        panel.setBackground(Color.decode("#D44239"));
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gc = new GridBagConstraints();
        gc.fill = GridBagConstraints.VERTICAL;
        gc.insets = new Insets(10, 10, 10, 10);
        gc.anchor = GridBagConstraints.WEST;

        eastPanel = new JPanel(new BorderLayout(10, 5));
        eastPanel.setPreferredSize(new Dimension(350, getHeight()));
        eastPanel.setMinimumSize(new Dimension(350, getHeight()));
        eastPanel.setMaximumSize(new Dimension(350, getHeight()));
        eastPanel.setBackground(Color.decode("#D44239"));
        
        //creer les composants
        btAddPoint = new JButton("Ajouter un point");
        btAddPoint.setBackground(Color.WHITE);
        btAddPoint.setForeground(Color.BLACK);
        btAddPoint.setOpaque(true);
        btAddPoint.setBorderPainted(false);
        btAddPoint.setFont(font);

        btClearPoint = new JButton("Supprimer un point");
        btClearPoint.setBackground(Color.WHITE);
        btClearPoint.setForeground(Color.BLACK);
        btClearPoint.setOpaque(true);
        btClearPoint.setBorderPainted(false);
        btClearPoint.setFont(font);

        btReset = new JButton("Réinitialiser");
        btReset.setBackground(Color.WHITE);
        btReset.setForeground(Color.BLACK);
        btReset.setOpaque(true);
        btReset.setBorderPainted(false);
        btReset.setFont(font);

        btBack = new JButton("<- Retour");

        btSearch = new JButton("Rechercher");
        btSearch.setFont(font);
        btSearch.setBackground(Color.BLACK);
        btSearch.setForeground(Color.WHITE);
        btSearch.setOpaque(true);
        btSearch.setBorderPainted(false);

        lblSelect = new JLabel("Sélectionner un parcours : ");
        lblSelect.setFont(font);
        lblSelect.setForeground(Color.WHITE);

        lblAddRandomPoint = new JLabel("Générer des points aléatoires : ");
        lblAddRandomPoint.setForeground(Color.WHITE);
        lblAddRandomPoint.setFont(font);

        lblOtherFonct = new JLabel("Autres Fonctionnalitées : ");
        lblOtherFonct.setForeground(Color.WHITE);
        lblOtherFonct.setFont(font);

        lblKmAlgo1 = new JLabel();
        lblKmAlgo1.setFont(new Font("Overpass", Font.BOLD, 13));

        lblKmAlgo2 = new JLabel();
        lblKmAlgo2.setFont(new Font("Overpass", Font.BOLD, 13));

        lblKmAlgo3 = new JLabel();
        lblKmAlgo3.setFont(new Font("Overpass", Font.BOLD, 13));

        lblKmAlgo4 = new JLabel();
        lblKmAlgo4.setFont(new Font("Overpass", Font.BOLD, 13));

        lblKmAlgo5 = new JLabel();
        lblKmAlgo5.setFont(new Font("Overpass", Font.BOLD, 13));

        lblTimeAlgo1 = new JLabel();
        lblTimeAlgo2 = new JLabel();
        lblTimeAlgo3 = new JLabel();
        lblTimeAlgo4 = new JLabel();
        lblTimeAlgo5 = new JLabel();

        tfAddRandomPoint = new JTextField(20);

        btDistanceTableAllPoint = new JButton("distances entre les points");
        btDistanceTableAllPoint.setBackground(Color.WHITE);
        btDistanceTableAllPoint.setForeground(Color.BLACK);
        btDistanceTableAllPoint.setOpaque(true);
        btDistanceTableAllPoint.setBorderPainted(false);
        btDistanceTableAllPoint.setFont(font);
        
        btDistanceTableOnePoint = new JButton("distances d'un point");
        btDistanceTableOnePoint.setBackground(Color.WHITE);
        btDistanceTableOnePoint.setForeground(Color.BLACK);
        btDistanceTableOnePoint.setOpaque(true);
        btDistanceTableOnePoint.setBorderPainted(false);
        btDistanceTableOnePoint.setFont(font);

        btLaunchAlgo1 = new JButton("Lancer");
        btLaunchAlgo1.setBackground(Color.decode("#D44239"));
        btLaunchAlgo1.setForeground(Color.WHITE);
        btLaunchAlgo1.setOpaque(true);
        btLaunchAlgo1.setBorderPainted(false);
        btLaunchAlgo1.setFont(new Font("Overpass", Font.BOLD, 12));

        btLaunchAlgo2 = new JButton("Lancer");
        btLaunchAlgo2.setBackground(Color.decode("#D44239"));
        btLaunchAlgo2.setForeground(Color.WHITE);
        btLaunchAlgo2.setOpaque(true);
        btLaunchAlgo2.setBorderPainted(false);
        btLaunchAlgo2.setFont(new Font("Overpass", Font.BOLD, 12));

        btLaunchAlgo3 = new JButton("Lancer");
        btLaunchAlgo3.setBackground(Color.decode("#D44239"));
        btLaunchAlgo3.setForeground(Color.WHITE);
        btLaunchAlgo3.setOpaque(true);
        btLaunchAlgo3.setBorderPainted(false);
        btLaunchAlgo3.setFont(new Font("Overpass", Font.BOLD, 12));

        btLaunchAlgo4 = new JButton("Lancer");
        btLaunchAlgo4.setBackground(Color.decode("#D44239"));
        btLaunchAlgo4.setForeground(Color.WHITE);
        btLaunchAlgo4.setOpaque(true);
        btLaunchAlgo4.setBorderPainted(false);
        btLaunchAlgo4.setFont(new Font("Overpass", Font.BOLD, 12));

        btLaunchAlgo5 = new JButton("Lancer");
        btLaunchAlgo5.setBackground(Color.decode("#D44239"));
        btLaunchAlgo5.setForeground(Color.WHITE);
        btLaunchAlgo5.setOpaque(true);
        btLaunchAlgo5.setBorderPainted(false);
        btLaunchAlgo5.setFont(new Font("Overpass", Font.BOLD, 12));

        btRoutePaper = new JButton("Feuille de route");
        btRoutePaper.setBackground(Color.black);
        btRoutePaper.setForeground(Color.WHITE);
        btRoutePaper.setOpaque(true);
        btRoutePaper.setBorderPainted(false);
        btRoutePaper.setFont(new Font("Overpass", Font.BOLD, 12));
        btRoutePaper.setEnabled(false);
        
        btQuit = new JButton("Quitter");

        File directory = new File(directoryPath);
        FilenameFilter txtFilter = (dir, name)
                -> name.toLowerCase().endsWith(".txt");
        String[] txtFiles = directory.list(txtFilter);

        cbReadFile = new JComboBox();
        cbReadFile.addItem("Aucun parcours séléctionner");
        for (int i = 0; i < txtFiles.length; i++) {
            cbReadFile.addItem(txtFiles[i]);
        }

        gc.gridx = 0;
        gc.gridy = 0;
        panel.add(lblSelect, gc);
        gc.gridy = 1;
        panel.add(cbReadFile, gc);
        gc.gridy = 3;
        panel.add(lblAddRandomPoint, gc);
        gc.gridy = 4;
        panel.add(tfAddRandomPoint, gc);
        gc.gridy = 5;
        panel.add(lblOtherFonct, gc);
        gc.gridy = 6;
        panel.add(btAddPoint, gc);
        gc.gridy = 7;
        panel.add(btClearPoint, gc);
        gc.gridy = 8;
        panel.add(btDistanceTableAllPoint, gc);
        gc.gridy = 9;
        panel.add(btDistanceTableOnePoint, gc);
        gc.gridy = 10;
        gc.anchor = GridBagConstraints.EAST;
        panel.add(btSearch, gc);
        gc.anchor = GridBagConstraints.CENTER;
        gc.gridy = 11;
        panel.add(btReset, gc);

        eastPanel.add(panel, BorderLayout.NORTH);
        globalPanel.add(eastPanel, BorderLayout.EAST);

        JPanel topBar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topBar.setBackground(Color.decode("#D44239"));
        topBar.setBorder(new LineBorder(Color.black));
        topBar.add(btBack);
        topBar.add(btQuit) ;

        globalPanel.add(map.getMapViewer(), BorderLayout.CENTER);
        globalPanel.add(topBar, BorderLayout.NORTH);

        this.setContentPane(globalPanel);
        this.setVisible(true);
    }
    void initLoadPanel(){
        loadingPanel = new JPanel(new GridBagLayout());
        loadingPanel.setBackground(Color.decode("#D44239"));
        loadingPanel.setPreferredSize(new Dimension(420, 700));        
        eastPanel.remove(panel);
        eastPanel.revalidate();
        eastPanel.repaint();
        eastPanel.add(loadingPanel);
    }
    void initComponentsSearch() {
        
        searchPanel = new JPanel(new GridBagLayout());
        searchPanel.setBackground(Color.decode("#D44239"));
        searchPanel.setPreferredSize(new Dimension(420, 700)); // largeur bien visible

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.NONE;
        gbc.insets = new Insets(10, 20, 10, 20); // marges internes
        gbc.anchor = GridBagConstraints.WEST;

        lblBestTravel = new JLabel("Le meilleur voyage :");
        lblBestTravel.setForeground(Color.WHITE);
        lblBestTravel.setFont(font);

        lblOthersTravel = new JLabel("Autres propositions :");
        lblOthersTravel.setForeground(Color.WHITE);
        lblOthersTravel.setFont(font);
        algoInfo();

        gbc.gridx = 0;
        gbc.gridy = 0;
        searchPanel.add(lblBestTravel, gbc);

        JPanel algo1 = createTravelPanel(tabAlgo[0].getName());

        gbc.gridy++;
        searchPanel.add(algo1, gbc);

        gbc.gridy++;
        searchPanel.add(lblOthersTravel, gbc);

        gbc.gridy++;
        searchPanel.add(createTravelPanel(tabAlgo[1].getName()), gbc);

        gbc.gridy++;
        searchPanel.add(createTravelPanel(tabAlgo[2].getName()), gbc);

        gbc.gridy++;
        searchPanel.add(createTravelPanel(tabAlgo[3].getName()), gbc);

        gbc.gridy++;
        searchPanel.add(createTravelPanel(tabAlgo[4].getName()), gbc);

        gbc.gridy++;
        gbc.anchor = GridBagConstraints.SOUTHEAST;

        searchPanel.add(btRoutePaper, gbc);

        // Affichage dans eastPanel
        eastPanel.remove(panel);
        eastPanel.revalidate();
        eastPanel.repaint();
        eastPanel.add(searchPanel);
    }

    private JPanel createTravelPanel(String algo) {

        JPanel travelPanel = new JPanel(new BorderLayout());
        travelPanel.setMinimumSize(new Dimension(336, 93));
        travelPanel.setPreferredSize(new Dimension(336, 93));
        travelPanel.setMaximumSize(new Dimension(336, 93));
        travelPanel.setBackground(Color.WHITE);
        travelPanel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));

        JLabel label = new JLabel(algo);
        label.setFont(new Font("Overpass", Font.BOLD, 13));
        label.setBorder(BorderFactory.createEmptyBorder(5, 10, 0, 10)); // marge
        travelPanel.add(label, BorderLayout.NORTH);

        JLabel lblTime = new JLabel("");
        lblTime.setFont(new Font("Overpass", Font.BOLD, 13));

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(Color.WHITE);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        JButton button = null;
        JLabel lblKm = null;

        if (algo.equals(tabAlgo[0].getName())) {
            button = btLaunchAlgo1;
            lblKm = lblKmAlgo1;
            lblTime = lblTimeAlgo1;
        } else if (algo.equals(tabAlgo[1].getName())) {
            button = btLaunchAlgo2;
            lblKm = lblKmAlgo2;
            lblTime = lblTimeAlgo2;
        } else if (algo.equals(tabAlgo[2].getName())) {
            button = btLaunchAlgo3;
            lblKm = lblKmAlgo3;
            lblTime = lblTimeAlgo3;
        } else if (algo.equals(tabAlgo[3].getName())) {
            button = btLaunchAlgo4;
            lblKm = lblKmAlgo4;
            lblTime = lblTimeAlgo4;
        } else if (algo.equals(tabAlgo[4].getName())) {
            button = btLaunchAlgo5;
            lblKm = lblKmAlgo5;
            lblTime = lblTimeAlgo5;
        }

        if (button != null && lblKm != null) {
            bottomPanel.add(button, BorderLayout.WEST);
            lblKm.setFont(new Font("Overpass", Font.BOLD, 13));
            bottomPanel.add(lblKm, BorderLayout.EAST);
            lblTime.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
            travelPanel.add(lblTime, BorderLayout.CENTER);
        }

        travelPanel.add(bottomPanel, BorderLayout.SOUTH);

        return travelPanel;
    }

    void initComponentsRoutePaper() {
        routePaperPanel = new JPanel();
        routePaperPanel.setPreferredSize(new Dimension(420, 700));
        routePaperPanel.setBackground(Color.white);

        routePaperPanel.setLayout(new GridBagLayout());
        GridBagConstraints gc = new GridBagConstraints();
        gc.fill = GridBagConstraints.VERTICAL;
        gc.insets = new Insets(10, 10, 10, 10);
        gc.anchor = GridBagConstraints.WEST;

        if (!btLaunchAlgo1.isEnabled()) {
            ArrayList<MyPoint> tab = tabAlgo[0].getCircuit() ;
            for(int i = 0 ; i<tab.size()-1; i++){
                MyPoint x = tab.get(i);
                MyPoint y = tab.get(i+1);
                String p1 = tab.get(i).getName();
                String p2 = tab.get(i+1).getName();
                JLabel lbl = new JLabel(p1+" - "+p2);
                lbl.setFont(new Font("Overpass", Font.PLAIN, 13));
                gc.gridx = 1 ;
                gc.gridy = i ;
                routePaperPanel.add(lbl,gc);
                JLabel lbldist = new JLabel(Math.round(x.calcDistance(y)) +" km");
                lbl.setFont(new Font("Overpass", Font.PLAIN, 13));
                gc.gridx = 2 ;
                gc.gridy = i ;
                routePaperPanel.add(lbldist,gc);
            }

        } else if (!btLaunchAlgo2.isEnabled()) {

        } else if (!btLaunchAlgo3.isEnabled()) {

        } else if (!btLaunchAlgo4.isEnabled()) {

        } else if (!btLaunchAlgo5.isEnabled()) {

        }

        eastPanel.remove(searchPanel);
        eastPanel.revalidate();
        eastPanel.repaint();
        eastPanel.add(routePaperPanel);
    }

    void initListener() {

        cbReadFile.addActionListener((e) -> {
            String reply = cbReadFile.getSelectedItem().toString();
            if (cbReadFile.getSelectedIndex() != 0) {
                MyFile file = new MyFile(reply, event);
                if (map instanceof EucliMap && file.isGEO()) {
                    globalPanel.remove(map.getMapViewer());
                    map = new GeoMap();
                    event = map.getEvent();
                    globalPanel.revalidate();
                    globalPanel.repaint();
                    globalPanel.add(map.getMapViewer(), BorderLayout.CENTER);
                    map.loadWaypoint(file);
                } else if (map instanceof GeoMap && file.isEUC_2D()) {
                    globalPanel.remove(map.getMapViewer());
                    map = new EucliMap();
                    event = map.getEvent();
                    globalPanel.revalidate();
                    globalPanel.repaint();
                    globalPanel.add(map.getMapViewer(), BorderLayout.CENTER);
                    map.loadWaypoint(file);
                } else {
                    map.loadWaypoint(file, true);
                }
                map.initWaypoint();
            }

        });

        tfAddRandomPoint.addActionListener((e) -> {
            String reply = tfAddRandomPoint.getText();
            if (!reply.matches("\\d+")) {
                JOptionPane.showMessageDialog(this, "Veuillez saisir un nombre pas des lettres.", "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }
            map.addRandomWaypoint(Integer.parseInt(reply));
        });

        btReset.addActionListener((e) -> {
            map.clearAllWaypoint();
            tfAddRandomPoint.setText("");
            cbReadFile.setSelectedIndex(0);

        });

        btSearch.addActionListener((e) -> {

            if (map.getArrayListPoint().size() <= 1) {
                JOptionPane.showMessageDialog(null, "Aucun point n'est disponible, aucune recherche peut être réalisée !", "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }
            initLoadPanel();
            initComponentsSearch();

        });

        btDistanceTableAllPoint.addActionListener((e) -> {
            if (map.getArrayListPoint().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Aucun point n'est disponible pour afficher les distances !", "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }
            Graph graph = new Graph(map.getArrayListPoint());

            double[][] matrix = graph.getMatrix();
            int n = graph.getPoints().size();

            String[] columnNames = new String[n + 1];
            columnNames[0] = "";

            for (int i = 0; i < n; i++) {
                columnNames[i + 1] = graph.getPoints().get(i).getName();
            }

            Object[][] data = new Object[n][n + 1];
            for (int i = 0; i < n; i++) {
                data[i][0] = graph.getPoints().get(i).getName();
                for (int j = 0; j < n; j++) {
                    data[i][j + 1] = String.format("%.2f", matrix[i][j]);
                }
            }

            distanceTable = new JTable(data, columnNames);
            distanceTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
            scrollPane = new JScrollPane(distanceTable);
            JOptionPane.showMessageDialog(null, scrollPane, "Tableau des distances", JOptionPane.INFORMATION_MESSAGE);

        });
        
        btDistanceTableOnePoint.addActionListener((e) -> {
            if (map.getArrayListPoint().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Aucun point n'est disponible pour afficher les distances !", "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (map instanceof GeoMap) {
                for (MyPoint point : map.getArrayListPoint()) {
                    JButton btn = point.getButton();

                    // Supprimer anciens écouteurs
                    for (MouseListener ml : btn.getMouseListeners()) {
                        btn.removeMouseListener(ml);
                    }

                    MouseAdapter clickToViewDistance = new MouseAdapter() {
                        @Override
                        public void mouseClicked(MouseEvent e) {
                            MyPoint selectedPoint = point;

                            ArrayList<MyPoint> allPoints = map.getArrayListPoint();

                            // Créer le tableau des distances
                            String[] columnNames = {"Nom du point", "Distance"};
                            String[][] data = new String[allPoints.size() - 1][2];

                            int index = 0;
                            for (MyPoint p : allPoints) {
                                if (!p.equals(selectedPoint)) {
                                    data[index][0] = p.getName();
                                    data[index][1] = String.format("%.2f", selectedPoint.calcDistance(p)) + " km";
                                    index++;
                                }
                            }

                            JTable table = new JTable(data, columnNames);
                            JScrollPane scrollPane = new JScrollPane(table);
                            scrollPane.setPreferredSize(new Dimension(300, 200));

                            JOptionPane.showMessageDialog(null, scrollPane,
                                    "Distances à partir de : " + selectedPoint.getName(),
                                    JOptionPane.INFORMATION_MESSAGE);
                        }
                    };

                    btn.addMouseListener(clickToViewDistance);
                }
            }
        });

        btAddPoint.addActionListener((e) -> {

            map.getMapViewer().addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    Point pointClicked = e.getPoint();
                    MyPoint point = null;

                    if (map instanceof GeoMap) {
                        GeoPosition geo = map.convertPointToGeo(pointClicked);
                        point = new GeoPoint(geo.getLatitude(), geo.getLongitude(), pointCounter + " : User", event);
                    } else if (map instanceof EucliMap) {
                        EucliMap eucliMap = (EucliMap) map;
                        int width = ((EucliMap) map).getMapViewer().getWidth();
                        int height = ((EucliMap) map).getMapViewer().getHeight();
                        int margin = 50;  // même marge que dans paintComponent

                        int xClick = pointClicked.x;
                        int yClick = pointClicked.y;

                        double logicalX = (xClick - margin) * eucliMap.getMaxX() / (width - 2 * margin);
                        double logicalY = (height - margin - yClick) * eucliMap.getMaxY() / (height - 2 * margin);

                        logicalX = Math.max(0, Math.min(logicalX, eucliMap.getMaxX()));
                        logicalY = Math.max(0, Math.min(logicalY, eucliMap.getMaxY()));

                        point = new EuclideanPoint(logicalX, logicalY, pointCounter + " : User", event);
                    }

                    map.addWaypoint(point);
                    pointCounter++;

                    map.getMapViewer().removeMouseListener(this);
                }
            });
        });

        btClearPoint.addActionListener((e) -> {
            if (map.getArrayListPoint().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Aucun point à supprimer !", "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (map instanceof GeoMap) {

                for (MyPoint point : map.getArrayListPoint()) {
                    JButton btn = point.getButton();

                    for (MouseListener ml : btn.getMouseListeners()) {
                        btn.removeMouseListener(ml);
                    }
                    map.setSuppressionMode(true);

                    MouseAdapter clickToDeleteGeo = new MouseAdapter() {
                        @Override
                        public void mouseClicked(MouseEvent e) {
                            map.clearWaypoint(point.getName());
                            map.repaint();
                            JOptionPane.showMessageDialog(null, "Point supprimé : " + point.getName() + " avec succès !");
                            btn.removeMouseListener(this);
                            map.setSuppressionMode(false);
                        }
                    };

                    btn.addMouseListener(clickToDeleteGeo);
                }
            } else if (map instanceof EucliMap) {
                EucliMap eucliMap = (EucliMap) map;

                MouseAdapter deleteByDistance = new MouseAdapter() {
                    @Override
                    public void mouseClicked(MouseEvent e) {
                        int margin = 50;
                        int width = eucliMap.getMapViewer().getWidth();
                        int height = eucliMap.getMapViewer().getHeight();

                        int clickX = e.getX();
                        int clickY = e.getY();

                        double logicalX = (clickX - margin) * eucliMap.getMaxX() / (width - 2 * margin);
                        double logicalY = (height - margin - clickY) * eucliMap.getMaxY() / (height - 2 * margin);

                        MyPoint toRemove = null;

                        for (MyPoint point : map.getArrayListPoint()) {
                            double dx = point.getX() - logicalX;
                            double dy = point.getY() - logicalY;
                            double dist = Math.sqrt(dx * dx + dy * dy);

                            if (dist <= 5) { 
                                toRemove = point;
                                break;
                            }
                        }

                        if (toRemove != null) {
                            map.clearWaypoint(toRemove.getName());
                            map.repaint();
                            JOptionPane.showMessageDialog(null, "Point supprimé : " + toRemove.getName() + " avec succès !");
                        } else {
                            JOptionPane.showMessageDialog(null, "Aucun point proche trouvé !");
                        }

                        map.getMapViewer().removeMouseListener(this);
                        map.setSuppressionMode(false);
                    }
                };

                map.getMapViewer().addMouseListener(deleteByDistance);
            }
        });

        btLaunchAlgo1.addActionListener((e) -> {
            executeAlgo(btLaunchAlgo1);
        });

        btLaunchAlgo2.addActionListener((e) -> {
            executeAlgo(btLaunchAlgo2);

        });
        btLaunchAlgo3.addActionListener((e) -> {
            executeAlgo(btLaunchAlgo3);

        });
        btLaunchAlgo4.addActionListener((e) -> {
            executeAlgo(btLaunchAlgo4);

        });
        btLaunchAlgo5.addActionListener((e) -> {
            executeAlgo(btLaunchAlgo5);

        });

        btRoutePaper.addActionListener((e) -> {
            initComponentsRoutePaper();
        });

        btBack.addActionListener((e) -> {
            if (containsComponent(eastPanel, panel)) {
                this.dispose();
                Home h = new Home();
            } else if (containsComponent(eastPanel, searchPanel)) {
                eastPanel.remove(searchPanel);
                eastPanel.revalidate();
                eastPanel.repaint();
                eastPanel.add(panel);
                map.clearAllWaypoint();
                tfAddRandomPoint.setText("");
                cbReadFile.setSelectedIndex(0);
            } else if (containsComponent(eastPanel, routePaperPanel)) {
                eastPanel.remove(routePaperPanel);
                eastPanel.revalidate();
                eastPanel.repaint();
                eastPanel.add(searchPanel);

            }
        });
        
        btQuit.addActionListener((e)->{
            System.exit(0); 
        });

    }

    public String getHeureActuelle() {
        LocalTime maintenant = LocalTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
        return maintenant.format(formatter);
    }

    public MyInterface getMyInterface() {
        return this;
    }

    public JPanel getEastPanel() {
        return eastPanel;
    }

    public JPanel getsearchPanel() {
        return searchPanel;
    }

    public JPanel getPanel() {
        return panel;
    }

    public JPanel getRoutePaperPanel() {
        return routePaperPanel;
    }

    public static boolean containsComponent(Container container, Component component) {
        Component[] components = container.getComponents();
        for (Component c : components) {
            if (c == component) {
                return true;
            }
        }
        return false;
    }

    private void algoInfo() {
        long distance;
        String duration;
        String hourFinal;
        Graph graph = new Graph(map.getArrayListPoint());
        // --- GREEDY ---
        ArrayList<MyPoint> circuit = graph.algorithmGreedyCircuit(0);
        distance = Math.round(MyPoint.calcDistancePath(circuit));
        double walkingTime = MyPoint.calcWalkingTime(distance); // durée en minutes
        hourFinal = addMinutesToCurrentTime(walkingTime);
        duration = formatDuration(Math.round(walkingTime));
        tabAlgo[0] = new Alghorithme("Algorithm Greedy", circuit, walkingTime, distance, hourFinal, duration);

        // --- INSERTION ---
        circuit = graph.algorithmInsertionCircuit();
        distance = Math.round(MyPoint.calcDistancePath(circuit));
        walkingTime = MyPoint.calcWalkingTime(distance);
        hourFinal = addMinutesToCurrentTime(walkingTime);
        duration = formatDuration(Math.round(walkingTime));
        tabAlgo[1] = new Alghorithme("Algorithm Insertion", circuit, walkingTime, distance, hourFinal, duration);

        // --- RANDOM ---
        circuit = graph.algorithm2Opt(tabAlgo[0].getCircuit());
        distance = Math.round(MyPoint.calcDistancePath(circuit));
        walkingTime = MyPoint.calcWalkingTime(distance);
        hourFinal = addMinutesToCurrentTime(walkingTime);
        duration = formatDuration(Math.round(walkingTime));
        tabAlgo[2] = new Alghorithme("Algorithm 2Opt greedy", circuit, walkingTime, distance, hourFinal, duration);

        circuit = graph.algorithm2Opt(tabAlgo[1].getCircuit());
        distance = Math.round(MyPoint.calcDistancePath(circuit));
        walkingTime = MyPoint.calcWalkingTime(distance);
        hourFinal = addMinutesToCurrentTime(walkingTime);
        duration = formatDuration(Math.round(walkingTime));
        tabAlgo[3] = new Alghorithme("Algorithm 2Opt insertion", circuit, walkingTime, distance, hourFinal, duration);

        circuit = graph.algorithm2Opt(graph.algorithmRandomCircuit());
        distance = Math.round(MyPoint.calcDistancePath(circuit));
        walkingTime = MyPoint.calcWalkingTime(distance);
        hourFinal = addMinutesToCurrentTime(walkingTime);
        duration = formatDuration(Math.round(walkingTime));
        tabAlgo[4] = new Alghorithme("Algorithm 2Opt random", circuit, walkingTime, distance, hourFinal, duration);

        Arrays.sort(tabAlgo, Comparator.comparingDouble(Alghorithme::getDistance));

        lblKmAlgo1.setText(tabAlgo[0].getDistance() + " km");
        lblTimeAlgo1.setText("Départ : " + getHeureActuelle() + " - Arrivée : " + tabAlgo[0].getHourFinal() + " (" + tabAlgo[0].getDuration() + ")");
        lblKmAlgo2.setText(tabAlgo[1].getDistance() + " km");
        lblTimeAlgo2.setText("Départ : " + getHeureActuelle() + " - Arrivée : " + tabAlgo[1].getHourFinal() + " (" + tabAlgo[1].getDuration() + ")");
        lblKmAlgo3.setText(tabAlgo[2].getDistance() + " km");
        lblTimeAlgo3.setText("Départ : " + getHeureActuelle() + " - Arrivée : " + tabAlgo[2].getHourFinal() + " (" + tabAlgo[2].getDuration() + ")");
        lblKmAlgo4.setText(tabAlgo[3].getDistance() + " km");
        lblTimeAlgo4.setText("Départ : " + getHeureActuelle() + " - Arrivée : " + tabAlgo[3].getHourFinal() + " (" + tabAlgo[3].getDuration() + ")");
        lblKmAlgo5.setText(tabAlgo[4].getDistance() + " km");
        lblTimeAlgo5.setText("Départ : " + getHeureActuelle() + " - Arrivée : " + tabAlgo[4].getHourFinal() + " (" + tabAlgo[4].getDuration() + ")");
    }

    private void enableAllButtonsExcept(JButton buttonToDisable) {
        btRoutePaper.setEnabled(true);
        btLaunchAlgo1.setEnabled(true);
        btLaunchAlgo3.setEnabled(true);
        btLaunchAlgo2.setEnabled(true);
        btLaunchAlgo4.setEnabled(true);
        btLaunchAlgo5.setEnabled(true);

        buttonToDisable.setEnabled(false);
    }

    private void executeAlgo(JButton sourceButton) {
        enableAllButtonsExcept(sourceButton);
        ArrayList<MyPoint> circuit = null;
        Graph graph = new Graph(map.getArrayListPoint());

        if (sourceButton == btLaunchAlgo1) {
            circuit = tabAlgo[0].getCircuit();
        } else if (sourceButton == btLaunchAlgo2) {
            circuit = tabAlgo[1].getCircuit();
        } else if (sourceButton == btLaunchAlgo3) {
            circuit = tabAlgo[2].getCircuit();
        } else if (sourceButton == btLaunchAlgo4) {
            circuit = tabAlgo[3].getCircuit();
        } else if (sourceButton == btLaunchAlgo5) {
            circuit = tabAlgo[4].getCircuit();
        }

        if (map instanceof EucliMap) {
            ((EucliMap) map).enableDrawingLines();
        }

        map.drawLineBetweenPoints(circuit);
    }

    public static String addMinutesToCurrentTime(double minutes) {
        int roundedMinutes = (int) Math.round(minutes);

        LocalTime now = LocalTime.now();

        LocalTime resultTime = now.plusMinutes(roundedMinutes);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");

        return resultTime.format(formatter);
    }

    public static long convertTimeToMinutes(String timeHHmm) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
        LocalTime time = LocalTime.parse(timeHHmm, formatter);
        return time.getHour() * 60 + time.getMinute();
    }

    public static String formatDuration(long durationInMinutes) {
        if (durationInMinutes < 1440) { // Less than 24 hours
            long hours = durationInMinutes / 60;
            long minutes = durationInMinutes % 60;
            return hours + "h " + minutes + "m";
        } else {
            long days = durationInMinutes / 1440; // 1440 minutes = 1 day
            return days + "j";
        }
    }

}
