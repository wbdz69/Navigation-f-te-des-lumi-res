/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package InterfaceGraphique;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.ActionEvent;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 *
 * @author wbdz
 */
public class Home extends JFrame {
    private JLabel txt1 ;
    private JLabel txt2 ;
    private JButton btMyInterface ;
    private JButton btIHMAvence ;
    
    public Home() {
        setTitle("Optimiseur de Parcours - Accueil");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Bandeau haut
        JPanel topBar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topBar.setBackground(Color.decode("#D44239"));
        JButton quitBtn = new JButton("Quitter");
        quitBtn.addActionListener(e -> dispose());
        topBar.add(quitBtn);
        add(topBar, BorderLayout.NORTH);

        // Contenu central
        JPanel centerPanel = new JPanel();
        centerPanel.setBackground(Color.decode("#F5F5F5"));
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(40, 100, 40, 100));

        JLabel title = new JLabel("Bienvenue sur l'Optimiseur de Parcours !");
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("<html><center>Optimisez vos trajets touristiques<br>en réduisant la distance totale parcourue.</center></html>");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 16));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton mapBtn = new JButton("🗺️ Accéder à la carte");
        mapBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        mapBtn.setBackground(Color.decode("#D44239"));
        mapBtn.setForeground(Color.WHITE);
        mapBtn.setFocusPainted(false);
        mapBtn.setFont(new Font("SansSerif", Font.BOLD, 16));
        mapBtn.addActionListener(e -> {
            new MyInterface(); // ton interface carte
            dispose();
        });

        JButton helpBtn = new JButton("❓ En savoir plus");
        helpBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        helpBtn.setFont(new Font("SansSerif", Font.PLAIN, 14));
        helpBtn.addActionListener(e -> JOptionPane.showMessageDialog(this,
            "L'application vous permet de générer des points à visiter\net calcule le meilleur ordre de visite avec un retour au point de départ.",
            "À propos", JOptionPane.INFORMATION_MESSAGE));

        centerPanel.add(title);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        centerPanel.add(subtitle);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 40)));
        centerPanel.add(mapBtn);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        centerPanel.add(helpBtn);

        add(centerPanel, BorderLayout.CENTER);

        setVisible(true);
    }
    
    void initComponent() {
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    this.setLocationRelativeTo(null);

    // Crée un JPanel personnalisé pour dessiner l'image en fond
    JPanel panneauGlobal = new JPanel() {
        Image image = new ImageIcon(getClass().getResource("/icon/imagefond.png")).getImage();

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.drawImage(image, 0, 0, getWidth(), getHeight(), this);
        }
    };

    panneauGlobal.setLayout(new BorderLayout(60, 40));

    JPanel panneauHaut = new JPanel();
    panneauHaut.setOpaque(false); 
    panneauHaut.setLayout(new BorderLayout(10, 5));

    JPanel panneauMilieu = new JPanel();
    panneauMilieu.setOpaque(false);
    panneauMilieu.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 5));

    JPanel panneauBas = new JPanel();
    panneauBas.setOpaque(false);
    panneauBas.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 5));

    
    txt1 = new JLabel("Bienvenue dans l'application d'optimisation de voyages pour la fête des Lumières !");
    txt1.setHorizontalAlignment(SwingConstants.CENTER);
    txt1.setForeground(Color.white);
    txt2 = new JLabel("Cliquez sur l'activité de votre choix");
    txt2.setHorizontalAlignment(SwingConstants.CENTER);
    txt2.setForeground(Color.white);
    btMyInterface = new JButton("IHM interface");
    btIHMAvence = new JButton("IHM avancée interface");

    panneauHaut.add(txt1, BorderLayout.NORTH);
    panneauHaut.add(txt2, BorderLayout.SOUTH);
    panneauMilieu.add(btMyInterface);
    panneauBas.add(btIHMAvence);

    
    panneauGlobal.add(panneauHaut, BorderLayout.NORTH);
    panneauGlobal.add(panneauMilieu, BorderLayout.CENTER);
    panneauGlobal.add(panneauBas, BorderLayout.SOUTH);

    this.setContentPane(panneauGlobal);
    this.pack();
    this.setVisible(true);
}

   
    
    void initListener(){
        btMyInterface.addActionListener((e)->{
            MyInterface m = new MyInterface();
        
        });
        
    }
    
  
    
}
