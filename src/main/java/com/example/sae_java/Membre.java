package com.example.sae_java;

/**
 * Classe representant ce qui peu être contenu dans une boîte
 */
public abstract class Membre extends Affichable{
    /**
     * nom du membre
     */
    private String nom;
    
    /**
     * visibilité du membre
     */
    private Visibilite visibilite;
    
    private Boolean isStatic;
    
    public Membre(String nom, Visibilite visibilite, Boolean isStatic){
        this.nom = nom;
        this.visibilite = visibilite;
        this.isStatic = isStatic;
    }
    
    public String getNom(){
        return nom;
    }
    
    public Visibilite getVisibilite(){
        return visibilite;
    }
    
    public boolean isStatic(){
        return isStatic;
    }
    
    public abstract String toString();
}
