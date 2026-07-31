/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package presentation.controleur;

import entite.Groupe;
import entite.Utilisateur;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;
import presentation.vue.GroupeUI;
import presentation.vue.UtilisateurUI;
import service.GroupeService;
import service.UtilisateurService;

/**
 *
 * @author SETH
 */
public class GroupeControleur {
    
    private final GroupeService service;
    
    public GroupeControleur(){
        this.service = new GroupeService();
    }
    
    public void demarrer(){
        GroupeUI groupeUI = new GroupeUI();
        groupeUI.interfaceGenerale();
        
        groupeUI.getBoutAjouter().addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                ajouterGroupe();
            }
        });
        groupeUI.getBoutModifier().addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                demanderPuisModifierGroupe();
            }
        });
        groupeUI.getBoutSupprimer().addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                demanderPuisSupprimerGroupe();
            }
        });
        groupeUI.getBoutLister().addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                listerGroupe();
            }
        });
        
    }
    
    public Groupe demanderGroupe(String titre){
        List<Groupe> groupes = service.listerGroupe();
        GroupeUI groupeUI = new GroupeUI();
        
        final Groupe[] resultat = new Groupe[1];
        groupeUI.interfaceRecherche(titre, groupes, selection -> {
            resultat[0] = selection;
        });
        
        return resultat[0];
    }
    
    public void ajouterGroupe(){
        Groupe groupe = new Groupe();
        GroupeUI groupeUI = new GroupeUI(groupe);
        groupeUI.interfaceAjout();
        groupeUI.getBoutEnregistrer().addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                groupeUI.RecupererGroupe();
                Groupe g = groupeUI.getGroupe();
                service.ajouterGroupe(g);
                groupeUI.fermerFrame();
            }
        });
    }
    
    public void demanderPuisModifierGroupe(){
        Groupe groupe = demanderGroupe("Choisir un groupe");
        if (groupe == null){
            return;
        }
        GroupeUI groupeUI = new GroupeUI(groupe);
        groupeUI.interfaceModif();
        groupeUI.getBoutEnregistrer().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                groupeUI.RecupererGroupe();
                Groupe g = groupeUI.getGroupe();
                service.modifierGroupe(g);
                groupeUI.fermerFrame();
            }
            
        });
    }
    
    public void demanderPuisSupprimerGroupe(){
        Groupe groupe = demanderGroupe("Choisir un groupe");
        if (groupe == null){
            return;
        }
        
        int confirmation = JOptionPane.showConfirmDialog(null,
                "Supprimer " + groupe.getNom() + " " + " ?",
                "Confirmation", JOptionPane.YES_NO_OPTION);
        
        if(confirmation == JOptionPane.YES_OPTION){
            service.supprimerGroupe(groupe);
            JOptionPane.showConfirmDialog(null, "Groupe supprimer avec succes.");
        }
    }
    
    public void listerGroupe() {
        List<Groupe> groupes = service.listerGroupe();
        GroupeUI groupeUI = new GroupeUI();
        groupeUI.interfaceLister(groupes);
    }
    
    public void listerGroupe(int id){
        service.listerGroupe(id);
    }
}
