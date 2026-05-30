/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exercice_interface;

import java.awt.Component;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

/**
 *
 * @author DG
 */
public class Panneau extends JScrollPane{
    private JPanel panel = new JPanel();
    
    public Panneau() {
        super();
        this.setViewportView(panel);
        this.setVisible(true);
    }
    
    @Override
    public Component add(Component comp) {
        return this.panel.add(comp);
    }
}
