package com.example.sae_java;

/**
 * Classes représentant un paramètre dans une méthode
 */
public class Parametre{
    /**
    nom du parametre
     */
    private String nom;
    
    /**
    type du parametre
     */
    private String type;
    
    public Parametre(String nom, String type){
        this.nom = nom;
        this.type = type;
    }
    
    public String getNom(){
        return nom;
    }
    
    public String getType(){
        return type;
    }
}
