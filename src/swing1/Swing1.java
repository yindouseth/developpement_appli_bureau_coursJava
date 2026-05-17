/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package swing1;

import java.awt.Color;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JWindow;

/**
 *
 * @author DG
 */
public class Swing1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
//        creerJDialog();
//        JOptionPane.showMessageDialog(null, "Opération bien effectuée");
        CreerJPanel_old();
    }
    
    public static void CreerJPanel(){
        MaFenetre fenetre = new MaFenetre();
        
        JPanel panell = new JPanel();
        panell.setBackground(Color.red);
        for (int i = 1; i <= 40; i++) {
            panell.add(new JButton("bouton-" + i));
        }
        //panell.setVisible(true);
        JScrollPane jSrollPane = new JScrollPane(panell);
        
        fenetre.add(jSrollPane);
        fenetre.setVisible(true);
    }
    
    public static void CreerJPanel_old(){
        JFrame fenetre = new JFrame();
        fenetre.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        JPanel panell = new JPanel();
        panell.setBackground(Color.red);
        for (int i = 1; i <= 40; i++) {
            panell.add(new JButton("bouton-" + i));
        }
        //panell.setVisible(true);
        JScrollPane jSrollPane = new JScrollPane(panell);
        
        fenetre.add(jSrollPane);
        fenetre.setVisible(true);
    }
    
    public static void creerJWindow() {
        JWindow w = new JWindow();
        w.setSize(300, 300);
        w.setLocation(500, 100);
        w.setVisible(true);
    }
    
     public static void creerJDialog(){
        JDialog dialogue = new JDialog();
        dialogue.setSize(300,150);
        dialogue.setTitle("Opération en cours ...");
        dialogue.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        dialogue.setVisible(true);
    }
    
    public static void creerJframe(){
      JFrame fenetre1 = new JFrame();    
      fenetre1.setSize(500, 300);
      fenetre1.setTitle("Fenêtre 1");
      fenetre1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      fenetre1.setVisible(true);

      JButton bouton1 = new JButton("Premier Button");
      JFrame fenetre2 = new JFrame();    
      fenetre2.setSize(500, 300);
      fenetre2.setTitle("Fenêtre 2");
      fenetre2.add(bouton1);
      fenetre2.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
      fenetre2.setVisible(true);
    }
}
