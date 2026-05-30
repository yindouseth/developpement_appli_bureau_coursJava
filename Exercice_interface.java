/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exercice_interface;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 *
 * @author DG
 */
public class Exercice_interface {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        CreerInterface();
    }
    
    public static void CreerInterface() {
        MaFenetre fenetre = new MaFenetre();
        
        // PANEL PRINCIPAL
        JPanel panelPrincipal = new JPanel(new BorderLayout());

        // entete
        JPanel panelEntete = new JPanel(new BorderLayout());
        panelEntete.setBackground(new Color(25, 35, 100));
        panelEntete.setPreferredSize(new Dimension(0, 50));

        JLabel labelConnecte = new JLabel("Connecté : username");
        labelConnecte.setForeground(Color.WHITE);
        panelEntete.add(labelConnecte, BorderLayout.EAST);

        panelPrincipal.add(panelEntete, BorderLayout.NORTH);

        // centre zone principale
        JPanel panelCentre = new JPanel(new BorderLayout());

        // sidebar 
        JPanel panelMenu = new JPanel();
        panelMenu.setLayout(new BoxLayout(panelMenu, BoxLayout.Y_AXIS));
        panelMenu.setBackground(new Color(210, 210, 210));
        panelMenu.setPreferredSize(new Dimension(220, 0));

        JLabel titreMenu = new JLabel("Menu");
        panelMenu.add(titreMenu);
//        panelMenu.add(Box.createVerticalStrut(5)); // espace

        String[] pages = {"Page 1", "Page 2", "Page 3", "Page 4", "Page 5"};
        for (String page : pages) {
            JLabel lien = new JLabel(page);
            panelMenu.add(lien);
//            panelMenu.add(Box.createVerticalStrut(3));
        }

        panelCentre.add(panelMenu, BorderLayout.WEST);

        // contenu centre
        JPanel panelContenu = new JPanel(new BorderLayout());
        panelContenu.setBackground(new Color(230, 230, 230));
        
        JLabel titreContenu = new JLabel("Titre de page 1");
        titreContenu.setFont(new Font("Arial", Font.PLAIN, 14));
        panelContenu.add(titreContenu, BorderLayout.NORTH);

        panelCentre.add(panelContenu, BorderLayout.CENTER);

        panelPrincipal.add(panelCentre, BorderLayout.CENTER);

        // footer
        JPanel panelFooter = new JPanel(new BorderLayout());
        panelFooter.setBackground(new Color(180, 200, 230));
        panelFooter.setPreferredSize(new Dimension(0, 40));

        JLabel labelCopyright = new JLabel("© copyright ...", SwingConstants.CENTER);
        panelFooter.add(labelCopyright, BorderLayout.CENTER);

        panelPrincipal.add(panelFooter, BorderLayout.SOUTH);

        // affichage
        fenetre.add(panelPrincipal);
        fenetre.setVisible(true);
    }
    
}
