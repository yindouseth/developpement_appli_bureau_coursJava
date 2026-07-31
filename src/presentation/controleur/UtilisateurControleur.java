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
import presentation.vue.UtilisateurUI;
import service.GroupeService;
import service.UtilisateurService;

/**
 *
 * @author SETH
 */
public class UtilisateurControleur {
    
    private final UtilisateurService service;
    private final GroupeService serviceGroupe;
    
    public UtilisateurControleur(){
        this.service = new UtilisateurService();
        this.serviceGroupe = new GroupeService();
    }
    
    public void demarrer(){
        UtilisateurUI utilisateurUI = new UtilisateurUI();
        utilisateurUI.interfaceGenerale();
        
        utilisateurUI.getBoutAjouter().addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                ajouterUtilisateur();
            }
        });
        
        utilisateurUI.getBoutModifier().addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                demanderPuisModifierUtilisateur();
            }
        });
        
        utilisateurUI.getBoutSupprimer().addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                demanderPuisSupprimerUtilisateur();
            }
        });
        
        utilisateurUI.getBoutLister().addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                listerUtilisateur();
            }
        });
        
    }
    
    public Utilisateur demanderUtilisateur(String titre){
        List<Utilisateur> utilisateurs = service.listerUtilisateur();
        UtilisateurUI utilisateurUI = new UtilisateurUI();
        
        final Utilisateur[] resultat = new Utilisateur[1];
        utilisateurUI.interfaceRecherche(titre, utilisateurs, selection -> {
            resultat[0] = selection;
        });
        
        return resultat[0];
    }
    
    public void ajouterUtilisateur(){
        List<Groupe> groupes = serviceGroupe.listerGroupe();
        Utilisateur utilisateur = new Utilisateur();
        UtilisateurUI utilisateurUI = new UtilisateurUI(utilisateur);
        utilisateurUI.interfaceAjoutModif("Modifier un utilisateur", groupes);
        utilisateurUI.getBoutEnregistrer().addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                utilisateurUI.RecupererUtilisateur();
                Utilisateur u = utilisateurUI.getUtilisateur();
                Integer id = utilisateurUI.getIdGroupeSelectionne();
                service.ajouterUtilisateur(u, id);
                utilisateurUI.fermerDialog();
            }
        });
        
    }
    
    public void demanderPuisModifierUtilisateur(){
        Utilisateur utilisateur = demanderUtilisateur("Choisir un utilisateur à modifier");
        if (utilisateur == null){
            return;
        }
        List<Groupe> groupes = serviceGroupe.listerGroupe();
        UtilisateurUI utilisateurUI = new UtilisateurUI(utilisateur);
        utilisateurUI.interfaceAjoutModif("Modifier un utilisateur", groupes);
        utilisateurUI.getBoutEnregistrer().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                utilisateurUI.RecupererUtilisateur();
                Utilisateur u = utilisateurUI.getUtilisateur();
                Integer id = utilisateurUI.getIdGroupeSelectionne();
                service.modifierUtilisateur(u, id);
                utilisateurUI.fermerDialog();
            }
        });
    }
    
    public void demanderPuisSupprimerUtilisateur(){
        Utilisateur utilisateur = demanderUtilisateur("Choisir un utilisateur à supprimer");
        if (utilisateur == null){
            return;
        }
        
        int confirmation = JOptionPane.showConfirmDialog(null, 
                "Supprimer " + utilisateur.getNom() + " " + utilisateur.getPrenom() + " ?",
                "Confirmation", JOptionPane.YES_NO_OPTION);
        
        if(confirmation == JOptionPane.YES_OPTION){
            service.supprimerUtilisateur(utilisateur);
            JOptionPane.showConfirmDialog(null, "Utilisateur supprimé.");
        }
    }
    
    public void listerUtilisateur(){
        List<Utilisateur> utilisateurs = service.listerUtilisateur();
        UtilisateurUI utilisateurUI = new UtilisateurUI();
        utilisateurUI.interfaceLister(utilisateurs);
    }
    
    public void listerUtilisateur(int id){
        service.listerUtilisateur(id);
    }
}
