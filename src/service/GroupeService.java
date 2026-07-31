/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import dao.GroupeDao;
import entite.Groupe;
import java.util.List;

/**
 *
 * @author SETH
 */
public class GroupeService {
    private final GroupeDao dao;
    
    public GroupeService(){
        this.dao = new GroupeDao();
    }
    
    public void ajouterGroupe(Groupe groupe){
        this.dao.ajouterGroupe(groupe);
    }
    
    public void supprimerGroupe(Groupe groupe){
        this.dao.supprimerGroupe(groupe);
    }
    
    public Groupe trouverGroupe(int id){
        return dao.trouverGroupe(id);
    }
    
    public Groupe modifierGroupe(Groupe groupe){
        return this.dao.modifierGroupe(groupe);
    }
    
    public List<Groupe> listerGroupe(){
        return this.dao.listerGroupe();
    }
    
    public void listerGroupe(int id){
        this.dao.listerGroupe(id);
    }
}
