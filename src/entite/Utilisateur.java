/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entite;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.io.Serializable;
import java.util.Objects;

/**
 *
 * @author SETH
 */

@Entity
@Table(name = "utilisateurs")
public class Utilisateur implements Serializable{
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer Id;
    
    @Column(name = "nom", length = 60, nullable = false)
    private String Nom;
    
    @Column(name = "prenom", length = 60, nullable = true)
    private String Prenom;
    
    @Column(name = "identifiant", length = 60, nullable = false)
    private String identifiant;
    
    @Column(name = "mot_de_passe", length = 60, nullable = true)
    private String motDePasse;
    
//    reference de l'objet groupe : clé étrangère
    @ManyToOne(cascade = CascadeType.PERSIST) // many utilisateur pour one groupe
    @JoinColumn(name = "id_groupe")
    private Groupe groupe;
    
    public Utilisateur(){
        
    }

    public Utilisateur(String Nom, String Prenom, String identifiant, String motDePasse) {
        this.Nom = Nom;
        this.Prenom = Prenom;
        this.identifiant = identifiant;
        this.motDePasse = motDePasse;
    }

    public Utilisateur(String Nom, String Prenom, String identifiant, String motDePasse, Groupe groupe) {
        this.Nom = Nom;
        this.Prenom = Prenom;
        this.identifiant = identifiant;
        this.motDePasse = motDePasse;
        this.groupe = groupe;
    }

    public Integer getId() {
        return Id;
    }

    public void setId(Integer Id) {
        this.Id = Id;
    }

    public String getNom() {
        return Nom;
    }

    public void setNom(String Nom) {
        this.Nom = Nom;
    }

    public String getPrenom() {
        return Prenom;
    }

    public void setPrenom(String Prenom) {
        this.Prenom = Prenom;
    }

    public String getIdentifiant() {
        return identifiant;
    }

    public void setIdentifiant(String identifiant) {
        this.identifiant = identifiant;
    }

    public String getMotDePasse() {
        return motDePasse;
    }

    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }

    public Groupe getGroupe() {
        return groupe;
    }

    public void setGroupe(Groupe groupe) {
        this.groupe = groupe;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 29 * hash + Objects.hashCode(this.Id);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Utilisateur other = (Utilisateur) obj;
        return Objects.equals(this.Id, other.Id);
    }

    @Override
    public String toString() {
        return "Utilisateur{" + "Id=" + Id + ", Nom=" + Nom + ", Prenom=" + Prenom + ", identifiant=" + identifiant + ", motDePasse=" + motDePasse + '}';
    }
    
    
}
