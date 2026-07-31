/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import dao.UtilisateurDao;
import entite.Utilisateur;
import java.util.List;

/**
 *
 * @author SETH
 */
public class UtilisateurService {
    
    private final UtilisateurDao dao;
    
    public UtilisateurService(){
        this.dao = new UtilisateurDao();
    }
    
    public void ajouterUtilisateur(Utilisateur utilisateur, int id){
        this.dao.ajouterUtilisateur(utilisateur, id);
    }
    
    public void supprimerUtilisateur(Utilisateur utilisateur){
        this.dao.supprimerUtilisateur(utilisateur);
    }
    
    public Utilisateur trouverUtilisateur(int id){
        return dao.trouverUtilisateur(id);
    }
    
    public Utilisateur modifierUtilisateur(Utilisateur utilisateur, int id){
        return this.dao.modifierUtilisateur(utilisateur, id);
    }
    
    public void listerUtilisateur(int id){
        this.dao.listerUtilisateur(id);
    }
    
    public List<Utilisateur> listerUtilisateur(){
        return this.dao.listerUtilisateur();
    }
}
