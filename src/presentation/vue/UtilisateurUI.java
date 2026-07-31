/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package presentation.vue;

import entite.Groupe;
import entite.Utilisateur;
import java.awt.BorderLayout;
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
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.WindowConstants;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author SETH
 */
public class UtilisateurUI {
    private final Utilisateur utilisateur;
    private JFrame frame;
    private JTable table;
    private JDialog dialogRecherche;
    
    private JTextField nom;
    private JTextField prenom;
    private JTextField identifiant;
    private JPasswordField motDePasse;
    private JComboBox<Integer> groupe;
    private JComboBox<Utilisateur> comboUtilisateurs;
    
    private JButton boutEnregistrer;
    private JButton boutAjouter;
    private JButton boutModifier;
    private JButton boutSupprimer;
    private JButton boutLister;
    private JButton boutRechercher;
    
    public UtilisateurUI(){
        this.utilisateur = null;
    }
    
    public UtilisateurUI(Utilisateur utilisateur){
        this.utilisateur = utilisateur;
    }
    
    public void interfaceGenerale(){
        frame = new JFrame("Gerer les utilisateurs");
        frame.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);
        FlowLayout layout = new FlowLayout();
        frame.setLayout(layout);
        
        boutAjouter = new JButton("Ajouter un utilisateur");
        boutModifier = new JButton("Modifier un utilisateur");
        boutSupprimer = new JButton("Supprimer un utilisateur");
        boutLister = new JButton("Lister un utilisateur");
        
        frame.add(boutAjouter);
        frame.add(boutModifier);
        frame.add(boutSupprimer);
        frame.add(boutLister);
        
        frame.setVisible(true);
    }
    
    public void interfaceLister(List<Utilisateur> utilisateurs){
        frame = new JFrame("Liste des utilisateurs");
        frame.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);
        String[] colonnes = {"Id", "Nom", "Prénom", "Identifiant", "Groupe"};
        DefaultTableModel model = new DefaultTableModel(colonnes, 0){
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        model.setRowCount(0);
        for (Utilisateur u : utilisateurs){
            Object[] ligne = {
                u.getId(),
                u.getNom(),
                u.getPrenom(),
                u.getIdentifiant(),
                u.getGroupe().getId()
            };
            model.addRow(ligne);
        }
        
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        frame.add(scrollPane);
        frame.setVisible(true);
    }
    
//    public void interfaceSupprimer(){
//        frame = new JFrame("Modifier un utilisateur");
//        frame.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
//        frame.setSize(400, 300);
//        GridBagLayout layout = new GridBagLayout();
//        GridBagConstraints c = new GridBagConstraints();
//        layout.setConstraints(frame, c);
//        frame.setLayout(layout);
//        
//        prenom = new JTextField(25);
//        boutEnregistrer = new JButton("Enregistrer");
//        
//        c.gridwidth = 1;
//        c.insets = new Insets(5, 5, 5, 5);
//        
//        c.gridx = 0;
//        c.gridy = 0;
//        frame.add(new JLabel("Nom"), c);
//        c.gridx = 1;
//        frame.add(prenom, c);
//        
//        c.gridx = 1;
//        c.gridy = 1;
//        frame.add(boutEnregistrer, c);
//        this.afficher();
//        frame.setVisible(true);
//    }
    
    public void interfaceAjoutModif(String titre, List<Groupe> groupes){
        dialogRecherche = new JDialog();
        dialogRecherche.setTitle(titre);
        dialogRecherche.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        dialogRecherche.setSize(400, 300);
        GridBagLayout layout = new GridBagLayout();
        GridBagConstraints c = new GridBagConstraints();
        layout.setConstraints(dialogRecherche, c);
        dialogRecherche.setLayout(layout);
        
        nom = new JTextField(25);
        prenom = new JTextField(25);
        identifiant = new JTextField(25);
        motDePasse = new JPasswordField(25);
        groupe = new JComboBox<>();
        for (Groupe g : groupes){
            groupe.addItem(g.getId());
        }
        boutEnregistrer = new JButton("Enregistrer");
        
        c.gridwidth = 1;
        c.insets = new Insets(5, 5, 5, 5);
        
        c.gridx = 0;
        c.gridy = 0;
        dialogRecherche.add(new JLabel("Nom"), c);
        c.gridx = 1;
        dialogRecherche.add(nom, c);
        
        c.gridx = 0;
        c.gridy = 1;
        dialogRecherche.add(new JLabel("Prénom"), c);
        c.gridx = 1;
        dialogRecherche.add(prenom, c);
        
        c.gridx = 0;
        c.gridy = 2;
        dialogRecherche.add(new JLabel("Identifiant"), c);
        c.gridx = 1;
        dialogRecherche.add(identifiant, c);
        
        c.gridx = 0;
        c.gridy = 3;
        dialogRecherche.add(new JLabel("Mot de passe"), c);
        c.gridx = 1;
        dialogRecherche.add(motDePasse, c);
        
        c.gridx = 0;
        c.gridy = 4;
        dialogRecherche.add(new JLabel("Groupe"), c);
        c.gridx = 1;
        dialogRecherche.add(groupe, c);
        
        c.gridx = 1;
        c.gridy = 5;
        dialogRecherche.add(boutEnregistrer, c);
        this.afficher();
        dialogRecherche.setVisible(true);
    }
    
//    public void interfaceAjout(){
//        interfaceAjoutModif("Ajouter un utilisateur", List<Groupe> groupes);
//    }
//    
//    
//    public void interfaceModif(){
//        interfaceAjoutModif("Modifier un utilisateur");
//    }
    
    public void interfaceRecherche(String titre, List<Utilisateur> utilisateurs, Consumer<Utilisateur> recuperer){
        dialogRecherche = new JDialog();
        dialogRecherche.setTitle(titre);
        dialogRecherche.setModal(true);
        dialogRecherche.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        dialogRecherche.setSize(400, 300);
        
        GridBagLayout layout = new GridBagLayout();
        GridBagConstraints c = new GridBagConstraints();
        layout.setConstraints(dialogRecherche, c);
        dialogRecherche.setLayout(layout);
        
        comboUtilisateurs = new JComboBox<>();
        for (Utilisateur u : utilisateurs){
            comboUtilisateurs.addItem(u);
        }
        
        boutRechercher = new JButton("Sélectionner");
        
        boutRechercher.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                Utilisateur utilisaeur = (Utilisateur) comboUtilisateurs.getSelectedItem();
                recuperer.accept(utilisaeur);
                dialogRecherche.dispose();
            }
            
        });
        c.gridwidth = 1;
        c.insets = new Insets(10, 10, 10, 10);
        
        c.gridx = 0;
        c.gridy = 0;
        dialogRecherche.add(new JLabel("Utilisateur :"), c);
        c.gridx = 1;
        dialogRecherche.add(comboUtilisateurs, c);
        
        c.gridx = 1;
        c.gridy = 1;
        dialogRecherche.add(boutRechercher, c);
        dialogRecherche.setLocationRelativeTo(null);
        dialogRecherche.setVisible(true);
    }
    
    public void RecupererUtilisateur(){
        this.utilisateur.setNom(nom.getText());
        this.utilisateur.setPrenom(prenom.getText());
        this.utilisateur.setIdentifiant(identifiant.getText());
        this.utilisateur.setMotDePasse(motDePasse.getText());
//        this.utilisateur.setGroupe(new Groupe(idSaisi));
    }
    
    public String getPrenomSaisi(){
        return prenom.getText();
    }
    
    public void RecupererNom(){
        this.utilisateur.setNom(nom.getText());
    }

    public Utilisateur getUtilisateur() {
        return utilisateur;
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
       
    public Integer getIdGroupeSelectionne(){
        return (Integer) groupe.getSelectedItem();
    }
    
    public Utilisateur getUtilisateurSelectionner(){
        return (Utilisateur) comboUtilisateurs.getSelectedItem();
    }
    
    public void afficher(){
        this.nom.setText(this.utilisateur.getNom());
        this.prenom.setText(this.utilisateur.getPrenom());
        this.identifiant.setText(this.utilisateur.getIdentifiant());
        this.motDePasse.setText(this.utilisateur.getMotDePasse());
        if (this.utilisateur.getGroupe() != null ){
            this.groupe.setSelectedItem(this.utilisateur.getGroupe().getId());
        }
    }
    
    public void fermerDialog(){
        dialogRecherche.dispose();
    }
    
    public void fermerFrame(){
        frame.dispose();
    }
}
