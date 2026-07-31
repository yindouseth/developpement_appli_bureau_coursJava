/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package presentation.vue;

import entite.Groupe;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.function.Consumer;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.WindowConstants;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author SETH
 */
public class GroupeUI {
    private final Groupe groupe;
    private JFrame frame;
    private JTable table;
    private JDialog dialogRecherche;
    
    private JTextField nom;
    private JTextField description;
    private JComboBox<Groupe> comboGroupes;
    
    private JButton boutEnregistrer;
    private JButton boutAjouter;
    private JButton boutModifier;
    private JButton boutSupprimer;
    private JButton boutLister;
    private JButton boutRechercher;
    
    public GroupeUI(){
        this.groupe = null;
    }
    
    public GroupeUI(Groupe groupe){
        this.groupe = groupe;
    }
    
    public void interfaceGenerale(){
        frame = new JFrame("Gerer les groupes");
        frame.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);
        FlowLayout layout = new FlowLayout();
        frame.setLayout(layout);
        
        boutAjouter = new JButton("Ajouter un groupe");
        boutModifier = new JButton("Modifier un groupe");
        boutSupprimer = new JButton("Supprimer un groupe");
        boutLister = new JButton("Lister un groupe");
        
        frame.add(boutAjouter);
        frame.add(boutModifier);
        frame.add(boutSupprimer);
        frame.add(boutLister);
        
        frame.setVisible(true);
    }
    
    public void interfaceLister(List<Groupe> groupes){
        frame = new JFrame("Liste des groupe");
        frame.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);
        String[] colonnes = {"Id", "Nom", "Description"};
        DefaultTableModel model = new DefaultTableModel(colonnes, 0){
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        model.setRowCount(0);
        for (Groupe g : groupes){
            Object[] ligne = {
                g.getId(),
                g.getNom(),
                g.getDescription()
            };
            model.addRow(ligne);
        }
        
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        frame.add(scrollPane);
        frame.setVisible(true);
    }
    
    public void interfaceAjoutModifier(String titre){
        frame = new JFrame(titre);
        frame.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);
        GridBagLayout layout = new GridBagLayout();
        GridBagConstraints c = new GridBagConstraints();
        layout.setConstraints(frame, c);
        frame.setLayout(layout);
        
        nom = new JTextField(25);
        description = new JTextField(25);
        boutEnregistrer = new JButton("Enregistrer");
        
        c.gridwidth = 1;
        c.insets = new Insets(5, 5, 5, 5);
        
        c.gridx = 0;
        c.gridy = 0;
        frame.add(new JLabel("Nom"), c);
        c.gridx = 1;
        frame.add(nom, c);
        
        c.gridx = 0;
        c.gridy = 1;
        frame.add(new JLabel("Description"), c);
        c.gridx = 1;
        frame.add(description, c);
        
        c.gridx = 1;
        c.gridy = 5;
        frame.add(boutEnregistrer, c);
        this.afficher();
        frame.setVisible(true);
    }
    
    public void interfaceAjout(){
        interfaceAjoutModifier("Ajouter un groupe");
    }
    
    public void interfaceModif(){
        interfaceAjoutModifier("Modifier un groupe");
    }
    
    public void interfaceRecherche(String titre, List<Groupe> groupes, Consumer<Groupe> onSelection) {
        dialogRecherche = new JDialog();
        dialogRecherche.setTitle(titre);
        dialogRecherche.setModal(true);
        dialogRecherche.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        dialogRecherche.setSize(400, 300);
        
        GridBagLayout layout = new GridBagLayout();
        GridBagConstraints c = new GridBagConstraints();
        layout.setConstraints(dialogRecherche, c);
        dialogRecherche.setLayout(layout);
        
        comboGroupes = new JComboBox<>();
        for (Groupe g : groupes){
            comboGroupes.addItem(g);
        }
        
        boutRechercher = new JButton("Sélectionner");
        
        boutRechercher.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                Groupe groupe = (Groupe) comboGroupes.getSelectedItem();
                onSelection.accept(groupe);
                fermerDialog();
            }
            
        });
        c.gridwidth = 1;
        c.insets = new Insets(10, 10, 10, 10);
        
        c.gridx = 0;
        c.gridy = 0;
        dialogRecherche.add(new JLabel("Utilisateur :"), c);
        c.gridx = 1;
        dialogRecherche.add(comboGroupes, c);
        
        c.gridx = 1;
        c.gridy = 1;
        dialogRecherche.add(boutRechercher, c);
        dialogRecherche.setLocationRelativeTo(null);
        dialogRecherche.setVisible(true);
    }
    
    public void RecupererGroupe(){
        this.groupe.setNom(nom.getText());
        this.groupe.setDescription(description.getText());
    }

    public Groupe getGroupe() {
        return groupe;
    }

    public JButton getBoutEnregistrer() {
        return boutEnregistrer;
    }

    public JButton getBoutAjouter() {
        return boutAjouter;
    }

    public JButton getBoutModifier() {
        return boutModifier;
    }

    public JButton getBoutSupprimer() {
        return boutSupprimer;
    }

    public JButton getBoutLister() {
        return boutLister;
    }

    public JButton getBoutRechercher() {
        return boutRechercher;
    }
    
    public Groupe getUtilisateurSelectionner(){
        return (Groupe) comboGroupes.getSelectedItem();
    }
    
    public void afficher(){
        this.nom.setText(this.groupe.getNom());
        this.description.setText(this.groupe.getDescription());
    }
    
    public void fermerDialog(){
        dialogRecherche.dispose();
    }
    
    public void fermerFrame(){
        frame.dispose();
    }
}
