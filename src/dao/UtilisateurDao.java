/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import entite.Groupe;
import entite.Utilisateur;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.NoResultException;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;
import java.util.List;

/**
 *
 * @author SETH
 */
public class UtilisateurDao {
    EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpaPU");
    
    public UtilisateurDao(){
        this.emf = Persistence.createEntityManagerFactory("jpaPU");
    }
    
    public void ajouterUtilisateur(Utilisateur utilisateur, int id) {
        
        EntityManager em = emf.createEntityManager();
        
        EntityTransaction transaction = em.getTransaction();
        try {
            Groupe groupe = em.getReference(Groupe.class, id);
            utilisateur.setGroupe(groupe);
            transaction.begin();
            em.persist(utilisateur);
            transaction.commit();
        } catch (Exception e) {
            transaction.rollback();
        }
    }
    
    public void supprimerUtilisateur(Utilisateur utilisateur) {
        EntityManager em = emf.createEntityManager();
        
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            TypedQuery<Utilisateur> query = em.createQuery("SELECT u FROM Utilisateur u WHERE u.Prenom = :prenom", Utilisateur.class);
            query.setParameter("prenom", utilisateur.getPrenom());
            Utilisateur u = query.getSingleResult();
            em.remove(u);
            transaction.commit();
        } catch (NoResultException ex) {
            transaction.rollback();
            System.out.println(ex.getMessage());
        } catch (Exception e) {
            transaction.rollback();
            System.out.println(e.getMessage());
        } finally {
            em.close();
        }
    }
    
    public Utilisateur modifierUtilisateur(Utilisateur utilisateur, int id){
        EntityManager em = emf.createEntityManager();
        
        Utilisateur u = em.find(Utilisateur.class, utilisateur.getId());
        Groupe g = em.find(Groupe.class, id);
        
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            u.setNom(utilisateur.getNom());
            u.setPrenom(utilisateur.getPrenom());
            u.setIdentifiant(utilisateur.getIdentifiant());
            u.setMotDePasse(utilisateur.getMotDePasse());
            u.setGroupe(g);
            transaction.commit();
            return u;
        } catch (Exception e) {
            transaction.rollback();
            return null;
        } finally {
            em.close();
        }
    }
    
    public Utilisateur trouverUtilisateur(int id){
        EntityManager em = emf.createEntityManager();
        
        try {
            Utilisateur u = em.find(Utilisateur.class, id);
            em.close();
            return u;
        } catch (Exception e) {
            return null;
        }
    }
    
    public List<Utilisateur> listerUtilisateur(){
        EntityManager em = emf.createEntityManager();
        
        try {
            TypedQuery<Utilisateur> query = em.createQuery("SELECT u FROM Utilisateur u", Utilisateur.class);
            List<Utilisateur> utilisateurs = query.getResultList();
            return utilisateurs;
//            int i = 1;
//            for (Utilisateur utilisateur : utilisateurs){
//                
//                System.out.println("utilisateur " + i
//                + ": id = " + utilisateur.getId()
//                + "; nom = " + utilisateur.getNom()
//                + "; prenom = " + utilisateur.getPrenom()
//                + "; identifiant = " + utilisateur.getIdentifiant()
//                + "; groupe = " + utilisateur.getGroupe());
//                i = i + 1;
//            }
        } finally  {
            em.close();
        }
    }
    
    public void listerUtilisateur(int id){
        EntityManager em = emf.createEntityManager();
        
        try {
            Utilisateur utilisateur = em.find(Utilisateur.class, id);
            if (utilisateur != null){
                System.out.println("utilisateur "
                + ": id = " + utilisateur.getId()
                + "; nom = " + utilisateur.getNom()
                + "; prenom = " + utilisateur.getPrenom()
                + "; identifiant = " + utilisateur.getIdentifiant()
                + "; groupe = " + utilisateur.getGroupe());
            }else {
                System.out.println("Le utilisateur dont l'id est : " + id + "n'existe pas.");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }finally {
            em.close();
        }
    }
}