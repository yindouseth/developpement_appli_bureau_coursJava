/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package jpa;

import entite.Groupe;
import entite.Utilisateur;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import presentation.controleur.GroupeControleur;
import presentation.controleur.UtilisateurControleur;
import presentation.vue.UtilisateurUI;

/**
 *
 * @author SETH
 */
public class Jpa {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
//        test2();
        UtilisateurControleur utilisateurControleur = new UtilisateurControleur();
        utilisateurControleur.demarrer();
        GroupeControleur groupeControleur = new GroupeControleur();
        groupeControleur.demarrer();
    }
    
    private static void test1(){
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpaPU");
        EntityManager em = emf.createEntityManager();
        
        Groupe g1 = new Groupe("Groupe 10", "premier Groupe");
        
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            em.persist(g1);
            transaction.commit();
        } catch (Exception e) {
            transaction.rollback();
        }
    }
    
    private static void test2(){
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpaPU");
        EntityManager em = emf.createEntityManager();
        
        Groupe g1 = new Groupe("Groupe 1", "deuxieme Groupe");
        Utilisateur u = new Utilisateur("PISSANG", "Seth", "yindouseth", "123123", g1);
        
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            em.persist(u);
            transaction.commit();
        } catch (Exception e) {
            transaction.rollback();
        }
    }
}
