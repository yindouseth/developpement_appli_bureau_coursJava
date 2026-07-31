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
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import java.util.List;

/**
 *
 * @author SETH
 */
public class GroupeDao {
    private final EntityManagerFactory emf;
    
    public GroupeDao(){
        this.emf = Persistence.createEntityManagerFactory("jpaPU");
    }
    
    public void ajouterGroupe(Groupe groupe) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        
        try {
            transaction.begin();
            em.persist(groupe);
            transaction.commit();
        } catch (Exception e) {
            transaction.rollback();
        } finally {
            em.close();
        }
    }
    
    public void supprimerGroupe(Groupe groupe) {
        EntityManager em = emf.createEntityManager();
        
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            TypedQuery<Groupe> query = em.createQuery("SELECT g FROM Groupe g WHERE g.nom = :nom", Groupe.class);
            query.setParameter("nom", groupe.getNom());
            Groupe g = query.getSingleResult();
            em.remove(g);
            transaction.commit();
        } catch (NoResultException ex) {
            transaction.rollback();
            System.out.println(ex.getMessage());
        } catch (Exception e) {
            transaction.rollback();
        } finally {
            em.close();
        }
    }
    
    public Groupe trouverGroupe(int id){
        EntityManager em = emf.createEntityManager();
        
        Groupe g = em.find(Groupe.class, id);
        em.close();
        return g;
    }
    
    public Groupe modifierGroupe(Groupe groupe){
        EntityManager em = emf.createEntityManager();
        
        Groupe g = em.find(Groupe.class, groupe.getId());
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            g.setNom(groupe.getNom());
            g.setDescription(groupe.getDescription());
            transaction.commit();
            return g;
        } catch (Exception e) {
            transaction.rollback();
            return null;
        } finally {
            em.close();
        }
    }
    
    public List<Groupe> listerGroupe(){
        EntityManager em = emf.createEntityManager();
        
        try {
            TypedQuery<Groupe> query = em.createQuery("SELECT p FROM Groupe p", Groupe.class);
            List<Groupe> groupes = query.getResultList();
            return groupes;
//            int i = 1;
//            for (Groupe groupe : groupes){
//                System.out.println("Groupe " + i
//                + ": id = " + groupe.getId()
//                + "; nom = " + groupe.getNom()
//                + "; description = " + groupe.getDescription());
//                i = i + 1;
//            }
        } finally  {
            em.close();
        }
    }
    
    public void listerGroupe(int id){
        EntityManager em = emf.createEntityManager();
        
        try {
            Groupe groupe = em.find(Groupe.class, id);
            if (groupe != null){
                System.out.println("Groupe " + id + ": id = " + groupe.getId() + "; nom = " + groupe.getNom() + "; description = " + groupe.getDescription());
            }else {
                System.out.println("Le groupe dont l'id est : " + id +"n'existe pas.");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }finally {
            em.close();
        }
    }
}
